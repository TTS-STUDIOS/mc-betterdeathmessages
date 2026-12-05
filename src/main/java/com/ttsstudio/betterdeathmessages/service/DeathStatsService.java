package com.ttsstudio.betterdeathmessages.service;

import com.ttsstudio.betterdeathmessages.model.PlayerDeathStats;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class DeathStatsService {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type STRING_MAP_TYPE =
        new TypeToken<Map<String, PlayerDeathStats>>() {}.getType();

    private final File dataFile;
    private final Map<UUID, PlayerDeathStats> stats = new ConcurrentHashMap<>();
    private volatile boolean dirty;

    public DeathStatsService(File dataFolder) {
        this.dataFile = new File(dataFolder, "deaths.json");
    }

    public PlayerDeathStats get(UUID uuid) {
        return stats.computeIfAbsent(uuid, k -> new PlayerDeathStats());
    }

    public synchronized void record(UUID uuid, String category) {
        PlayerDeathStats s = get(uuid);
        s.totalDeaths++;
        s.deathsByCategory.merge(category, 1, Integer::sum);
        s.currentKillStreak = 0;
    }

    public synchronized void recordKill(UUID uuid) {
        recordKill(uuid, true);
    }

    /** A farmed kill still counts as a kill, but leaves the streak where it was. */
    public synchronized void recordKill(UUID uuid, boolean raisesStreak) {
        PlayerDeathStats s = get(uuid);
        s.totalKills++;
        if (!raisesStreak) return;
        s.currentKillStreak++;
        if (s.currentKillStreak > s.longestKillStreak) {
            s.longestKillStreak = s.currentKillStreak;
        }
    }

    /** Something changed since the last write; the periodic saver picks it up. */
    public void markDirty() { dirty = true; }

    /** Writes only when something changed. */
    public synchronized void saveIfDirty() {
        if (dirty) save();
    }

    // Synchronized with record(): two deaths at once wrote the file together.
    // Written to a temp file and moved over, so a crash mid-write never leaves a half file.
    public synchronized void save() {
        dirty = false;
        Map<String, PlayerDeathStats> serializable = new HashMap<>();
        stats.forEach((uuid, s) -> serializable.put(uuid.toString(), s));
        File tmp = new File(dataFile.getParentFile(), dataFile.getName() + ".tmp");
        try (Writer w = new OutputStreamWriter(new FileOutputStream(tmp), java.nio.charset.StandardCharsets.UTF_8)) {
            GSON.toJson(serializable, w);
        } catch (IOException e) {
            dirty = true;
            throw new UncheckedIOException(e);
        }
        try {
            try {
                Files.move(tmp.toPath(), dataFile.toPath(),
                    StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(tmp.toPath(), dataFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            dirty = true;
            throw new UncheckedIOException(e);
        }
    }

    public void load() {
        if (!dataFile.exists()) return;
        try (Reader r = new InputStreamReader(new FileInputStream(dataFile), java.nio.charset.StandardCharsets.UTF_8)) {
            Map<String, PlayerDeathStats> loaded = GSON.fromJson(r, STRING_MAP_TYPE);
            if (loaded != null) {
                loaded.forEach((k, v) -> stats.put(UUID.fromString(k), v));
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (RuntimeException unreadable) {
            // A damaged deaths.json must not stop the plugin from starting.
            File aside = new File(dataFile.getParentFile(), "deaths.json.broken");
            dataFile.renameTo(aside);
            java.util.logging.Logger.getLogger("BetterDeathMessages").warning(
                "deaths.json could not be read and was set aside as " + aside.getName() + ": " + unreadable.getMessage());
        }
    }

    public java.util.Map<UUID, PlayerDeathStats> getAllStats() {
        return java.util.Collections.unmodifiableMap(stats);
    }
}
