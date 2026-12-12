package com.ttsstudio.betterdeathmessages.lastwords;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.LongSupplier;

public class LastWordsCache {

    private final Map<UUID, Entry> data = new ConcurrentHashMap<>();
    private final long ttlMillis;
    private final LongSupplier clock;

    public LastWordsCache(long ttlMillis) {
        this(ttlMillis, System::currentTimeMillis);
    }

    LastWordsCache(long ttlMillis, LongSupplier clock) {
        this.ttlMillis = ttlMillis;
        this.clock = clock;
    }

    public void put(UUID uuid, String message) {
        data.put(uuid, new Entry(message, clock.getAsLong()));
    }

    public Optional<String> get(UUID uuid) {
        Entry e = data.get(uuid);
        if (e == null) return Optional.empty();
        if (clock.getAsLong() - e.timestamp() > ttlMillis) {
            data.remove(uuid);
            return Optional.empty();
        }
        return Optional.of(e.message());
    }

    public void purgeExpired() {
        long now = clock.getAsLong();
        data.entrySet().removeIf(e -> now - e.getValue().timestamp() > ttlMillis);
    }

    private record Entry(String message, long timestamp) {}
}
