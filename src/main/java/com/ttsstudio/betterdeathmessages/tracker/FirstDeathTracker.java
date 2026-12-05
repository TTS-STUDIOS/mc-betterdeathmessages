package com.ttsstudio.betterdeathmessages.tracker;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class FirstDeathTracker {

    private final Set<UUID> diedToday = ConcurrentHashMap.newKeySet();
    private final ZoneId zone;
    private volatile LocalDate currentDate;

    public FirstDeathTracker() {
        this(ZoneId.systemDefault());
    }

    public FirstDeathTracker(ZoneId zone) {
        this.zone = zone;
        this.currentDate = LocalDate.now(zone);
    }

    public boolean isFirstTodayAndRecord(UUID uuid) {
        return isFirstTodayAndRecord(uuid, LocalDate.now(zone));
    }

    boolean isFirstTodayAndRecord(UUID uuid, LocalDate today) {
        if (!today.equals(currentDate)) {
            currentDate = today;
            diedToday.clear();
        }
        return diedToday.add(uuid);
    }
}
