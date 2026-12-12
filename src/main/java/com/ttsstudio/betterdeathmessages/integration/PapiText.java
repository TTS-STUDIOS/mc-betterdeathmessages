package com.ttsstudio.betterdeathmessages.integration;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;

public final class PapiText {

    private PapiText() {}

    public static String value(Player player, String identifier) {
        return PlaceholderAPI.setPlaceholders(player, "%" + identifier + "%");
    }
}
