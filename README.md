# slimefun-essentials-neoforge

NeoForge **26.3** / Java **25** client companion port of [Slimefun Essentials](https://modrinth.com/mod/slimefun-essentials) ([JustAHuman-xD/SlimefunEssentials](https://github.com/JustAHuman-xD/SlimefunEssentials), MIT).

Targets **[ImAZEre/slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge)** — **not** the Bukkit Slimefun4 plugin.

## Versions

| Component | Version |
| --- | --- |
| Minecraft | **26.3** |
| NeoForge | **26.3.0.119** |
| Java toolchain | **25** |
| Mod id | `slimefun_essentials` |
| Group | `io.github.imazere.slimefunessentials` |
| License | MIT |

MDK layout mirrors [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) / [NeoForge MDK 26.3](https://github.com/NeoForgeMDKs/MDK-26.3-ModDevGradle).

## Phase status

| Phase | Scope | Status |
| --- | --- | --- |
| **1** | Scaffold + compileable port skeleton (config, item/recipe listing stubs, EMI/JEI/REI/Jade/Cloth detection stubs) | **This PR** |
| **2** | Rewire to slimefun4-neoforge BoundItem / BoundBlock / RecipeRegistry (CORE) | Queued |
| **3** | Addon Waves 1–3 + Mechanization discovery | Queued |

### Upstream dependency note (important)

The original Fabric mod required **Slimefun Server Essentials** on the server and used plugin CustomModelData / Slimefun IDs over S2C payloads. **Phase 1 does not implement that protocol.** Phase 2 replaces it with ImAZEre NeoForge APIs.

## What compiles in Phase 1

- NeoForge mod entry (`slimefun_essentials`) + client-only bootstrap
- JSON config (`config/slimefun_essentials.json`) with upstream keys
- Client item / recipe / category listing stubs (`SlimefunClientRegistry`)
- Optional companion **stubs** (detect-only, no EMI/JEI/REI/Jade/Cloth API compile deps): EMI, JEI (`jei-26.3-neoforge` 31.25.x), REI (26.3.823), Jade (26.3.5+neoforge), Cloth Config (26.3.161)
- MIT license + upstream GUI textures / lang keys

## What is stubbed / deferred

- Slimefun Server Essentials packet codecs and reload screens
- Real EMI/JEI/REI recipe plugins and Jade block providers
- Cloth Config GUI (JSON config still works)
- BoundItem/BoundBlock/RecipeRegistry bridge (Phase 2)

## Build

```bash
./gradlew build
```

Requires network for Gradle, NeoForge, and the Java 25 toolchain (Foojay resolver).

## Attribution

Port based on JustAHuman-xD's SlimefunEssentials (MIT). NeoForge adaptation by ImAZEre.
