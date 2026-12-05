package com.ttsstudio.betterdeathmessages.tracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DayTrackersTest {

    @Test
    void firstBlood_oncePerDay() {
        FirstBloodTracker t = new FirstBloodTracker();
        LocalDate d = LocalDate.of(2026, 12, 5);
        assertTrue(t.isFirstTodayAndRecord(d));
        assertFalse(t.isFirstTodayAndRecord(d));
        assertTrue(t.isFirstTodayAndRecord(d.plusDays(1)));
    }

    @Test
    void firstDeath_resetsWhenTheDayChanges() {
        FirstDeathTracker t = new FirstDeathTracker(java.time.ZoneId.of("America/Mexico_City"));
        UUID a = UUID.randomUUID();
        LocalDate d = LocalDate.of(2026, 12, 5);
        assertTrue(t.isFirstTodayAndRecord(a, d));
        assertFalse(t.isFirstTodayAndRecord(a, d));
        assertTrue(t.isFirstTodayAndRecord(a, d.plusDays(1)));
    }

    @Test
    void zoneDecidesTheDay() {
        // 06:00 in Madrid on the 5th is still the 4th in Mexico City
        var utc = java.time.ZonedDateTime.of(2026, 12, 5, 5, 0, 0, 0, java.time.ZoneId.of("UTC"));
        assertEquals(LocalDate.of(2026, 12, 4), utc.withZoneSameInstant(java.time.ZoneId.of("America/Mexico_City")).toLocalDate());
        assertEquals(LocalDate.of(2026, 12, 5), utc.withZoneSameInstant(java.time.ZoneId.of("Europe/Madrid")).toLocalDate());
    }
}
