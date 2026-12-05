package com.ttsstudio.betterdeathmessages.tracker;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.concurrent.atomic.AtomicReference;

public class FirstBloodTracker {

    private final AtomicReference<LocalDate> lastBloodDate = new AtomicReference<>(null);
    private final ZoneId zone;

    public FirstBloodTracker() {
        this(ZoneId.systemDefault());
    }

    public FirstBloodTracker(ZoneId zone) {
        this.zone = zone;
    }

    public boolean isFirstTodayAndRecord() {
        return isFirstTodayAndRecord(LocalDate.now(zone));
    }

    boolean isFirstTodayAndRecord(LocalDate today) {
        LocalDate prev = lastBloodDate.get();
        if (today.equals(prev)) return false;
        return lastBloodDate.compareAndSet(prev, today);
    }
}
