> 🌐 **English** · [Español](es/PlaceholderAPI.md)

# 📊 PlaceholderAPI

The `bdm` expansion is inside the BetterDeathMessages jar. Install [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/), restart the server, and the four placeholders below work in any plugin that reads PlaceholderAPI: scoreboards, TAB, chat formats, holograms.

There is nothing to download with `/papi ecloud`.

---

## ⚙️ Setup

1. Put PlaceholderAPI in `plugins/` and restart. BetterDeathMessages registers `bdm` when it starts, and only if PlaceholderAPI is already enabled, so adding PlaceholderAPI later needs a restart (`/papi reload` is not enough).
2. Check it with:

```
/papi parse me %bdm_kills%
```

It prints a number. If it prints `%bdm_kills%` back, the expansion is not registered: restart the server with PlaceholderAPI installed.

The expansion survives `/papi reload`.

---

## 📋 Placeholders

| Placeholder | Returns | Example |
|-------------|---------|---------|
| `%bdm_kills%` | Players this player has killed, all time | `89` |
| `%bdm_deaths_total%` | Times this player has died, from any cause | `47` |
| `%bdm_kdr%` | Kills divided by deaths, two decimals | `1.89` |
| `%bdm_killstreak%` | Kills since this player last died | `3` |

### How each one is counted

- **`%bdm_kills%`** goes up when this player kills another player, by hit or by projectile. Killing yourself or an NPC (Citizens and similar) does not count.
- **`%bdm_deaths_total%`** counts every death: falls, lava, mobs, PvP, the void, everything.
- **`%bdm_kdr%`** is `kills / deaths`, with deaths counted as at least 1, and always uses a dot as the decimal mark. A new player shows `0.00`; 10 kills and no deaths shows `10.00`.
- **`%bdm_killstreak%`** goes back to `0` on any death. Kills blocked by the anti-farming rules in `config.yml` (`kill-streaks.same-victim` and `min-victim-alive-seconds`) still add to `%bdm_kills%` but do not raise the streak.

The longest streak is saved too; it shows in `/deaths` and in the hover of PvP death messages, but there is no placeholder for it.

### Offline players

The placeholders only have a value for players who are online. For an offline player they return an empty text. To show the best players, use `/deaths top killers` or `/deaths top deaths`.

### Where the numbers come from

Stats live in memory and are saved to `plugins/BetterDeathMessages/deaths.json` once a minute and when the server stops. Reading a placeholder never touches the disk.

---

## 💡 Examples

Scoreboard lines:

```yaml
- "&7Kills: &a%bdm_kills%"
- "&7Deaths: &c%bdm_deaths_total%"
- "&7KDR: &e%bdm_kdr%"
- "&7Streak: &6%bdm_killstreak%"
```

Chat format in a chat plugin that reads PlaceholderAPI:

```
&7[&e%bdm_kdr%&7] {name}&7: {message}
```

---

🏠 [Home](Home) · 🎮 [Commands & Permissions](Commands-and-Permissions) · ⚙️ [Configuration](Configuration)
