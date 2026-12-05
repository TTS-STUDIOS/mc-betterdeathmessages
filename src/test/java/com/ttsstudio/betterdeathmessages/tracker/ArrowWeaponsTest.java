package com.ttsstudio.betterdeathmessages.tracker;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ArrowWeaponsTest {

    @Test
    void unknownProjectile_isNull() {
        assertNull(new ArrowWeapons(4).bowOf(UUID.randomUUID()));
    }

    @Test
    void nullBow_isIgnored() {
        ArrowWeapons w = new ArrowWeapons(4);
        UUID id = UUID.randomUUID();
        w.shot(id, null);
        assertNull(w.bowOf(id));
    }
}
