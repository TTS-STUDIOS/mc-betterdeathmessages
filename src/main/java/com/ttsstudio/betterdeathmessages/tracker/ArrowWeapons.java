package com.ttsstudio.betterdeathmessages.tracker;

import org.bukkit.inventory.ItemStack;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/** The bow an arrow left, so a kill reads "with Bow" even if the shooter has switched items since. */
public final class ArrowWeapons {

    private final Map<UUID, ItemStack> shots;

    public ArrowWeapons(int capacity) {
        this.shots = new LinkedHashMap<>(16, 0.75f, false) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<UUID, ItemStack> eldest) {
                return size() > capacity;
            }
        };
    }

    public synchronized void shot(UUID projectile, ItemStack bow) {
        if (bow != null) shots.put(projectile, bow.clone());
    }

    /** The bow that fired this projectile, or {@code null} when it was not seen leaving one. */
    public synchronized ItemStack bowOf(UUID projectile) {
        ItemStack bow = shots.get(projectile);
        return bow == null ? null : bow.clone();
    }

    public synchronized void landed(UUID projectile) {
        shots.remove(projectile);
    }
}
