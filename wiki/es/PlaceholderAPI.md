> 🌐 [English](../PlaceholderAPI.md) · **Español**

# 📊 PlaceholderAPI

La expansión `bdm` va dentro del jar de BetterDeathMessages. Instala [PlaceholderAPI](https://www.spigotmc.org/resources/placeholderapi.6245/), reinicia el servidor y los cuatro placeholders de abajo funcionan en cualquier plugin que lea PlaceholderAPI: marcadores, TAB, formatos de chat, hologramas.

No hay nada que descargar con `/papi ecloud`.

---

## ⚙️ Puesta en marcha

1. Pon PlaceholderAPI en `plugins/` y reinicia. BetterDeathMessages registra `bdm` al arrancar, y solo si PlaceholderAPI ya está activo, así que si añades PlaceholderAPI después hay que reiniciar (`/papi reload` no basta).
2. Compruébalo con:

```
/papi parse me %bdm_kills%
```

Saca un número. Si devuelve `%bdm_kills%` tal cual, la expansión no está registrada: reinicia el servidor con PlaceholderAPI instalado.

La expansión sigue ahí tras `/papi reload`.

---

## 📋 Placeholders

| Placeholder | Devuelve | Ejemplo |
|-------------|----------|---------|
| `%bdm_kills%` | Jugadores que ha matado, en total | `89` |
| `%bdm_deaths_total%` | Veces que ha muerto, por cualquier causa | `47` |
| `%bdm_kdr%` | Bajas entre muertes, con dos decimales | `1.89` |
| `%bdm_killstreak%` | Bajas desde su última muerte | `3` |

### Cómo se cuenta cada uno

- **`%bdm_kills%`** sube cuando este jugador mata a otro jugador, a golpe o con proyectil. Matarse a uno mismo o a un NPC (Citizens y parecidos) no cuenta.
- **`%bdm_deaths_total%`** cuenta todas las muertes: caídas, lava, mobs, PvP, el vacío, todo.
- **`%bdm_kdr%`** es `bajas / muertes`, contando al menos 1 muerte, y siempre con punto decimal. Un jugador nuevo ve `0.00`; 10 bajas sin morir dan `10.00`.
- **`%bdm_killstreak%`** vuelve a `0` con cualquier muerte. Las bajas que frena el antigranjeo de `config.yml` (`kill-streaks.same-victim` y `min-victim-alive-seconds`) suman en `%bdm_kills%` pero no suben la racha.

La racha más larga también se guarda; sale en `/deaths` y al pasar el ratón por los mensajes de muerte en PvP, pero no tiene placeholder.

### Jugadores desconectados

Los placeholders solo tienen valor para jugadores conectados. Con uno desconectado devuelven un texto vacío. Para enseñar a los mejores, usa `/deaths top killers` o `/deaths top deaths`.

### De dónde salen las cifras

Las estadísticas están en memoria y se guardan en `plugins/BetterDeathMessages/deaths.json` una vez por minuto y al apagar el servidor. Leer un placeholder nunca toca el disco.

---

## 💡 Ejemplos

Líneas de marcador:

```yaml
- "&7Bajas: &a%bdm_kills%"
- "&7Muertes: &c%bdm_deaths_total%"
- "&7KDR: &e%bdm_kdr%"
- "&7Racha: &6%bdm_killstreak%"
```

Formato de chat en un plugin de chat que lea PlaceholderAPI:

```
&7[&e%bdm_kdr%&7] {name}&7: {message}
```

---

🏠 [Inicio](Home.md) · 🎮 [Comandos y Permisos](Comandos-y-Permisos.md) · ⚙️ [Configuración](Configuracion.md)
