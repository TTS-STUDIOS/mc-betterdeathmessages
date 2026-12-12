package com.ttsstudio.betterdeathmessages.cfg;

import com.ttsstudio.sdk.i18n.LocaleManager;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public final class MessageManager {

    private static final String FALLBACK_LOCALE = "en";

    private final JavaPlugin plugin;
    private final ConfigManager config;
    private LocaleManager locales;
    private FileConfiguration templates;

    public MessageManager(JavaPlugin plugin, ConfigManager config) {
        this.plugin = plugin;
        this.config = config;
    }

    public void reload() {
        String locale = config.language();
        this.locales = new LocaleManager(plugin, locale, FALLBACK_LOCALE);
        locales.reload();

        this.templates = loadTemplates(locale);
    }

    public String raw(String key)                                   { return locales.raw(key); }
    public String get(String key)                                   { return locales.get(key); }
    public String get(String key, Map<String, String> placeholders) { return locales.get(key, placeholders); }
    public String get(String key, String p1, String v1)             { return locales.get(key, p1, v1); }
    public String get(String key, String p1, String v1, String p2, String v2) {
        return locales.get(key, p1, v1, p2, v2);
    }

    public FileConfiguration getTemplates() { return templates; }

    private FileConfiguration loadTemplates(String locale) {
        File dataFile = new File(plugin.getDataFolder(), "lang/" + locale + ".yml");
        if (dataFile.exists()) {
            YamlConfiguration edited = YamlConfiguration.loadConfiguration(dataFile);
            InputStream bundled = plugin.getResource("lang/" + locale + ".yml");
            if (bundled != null) {
                edited.setDefaults(YamlConfiguration.loadConfiguration(
                    new InputStreamReader(bundled, StandardCharsets.UTF_8)));
            }
            return edited;
        }
        InputStream bundled = plugin.getResource("lang/" + locale + ".yml");
        if (bundled != null) {
            return YamlConfiguration.loadConfiguration(
                new InputStreamReader(bundled, StandardCharsets.UTF_8));
        }
        InputStream fallback = plugin.getResource("lang/" + FALLBACK_LOCALE + ".yml");
        if (fallback != null) {
            return YamlConfiguration.loadConfiguration(
                new InputStreamReader(fallback, StandardCharsets.UTF_8));
        }
        return new YamlConfiguration();
    }
}
