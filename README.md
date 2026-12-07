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
| Core dependency | `io.github.imazere.slimefun:slimefun:0.1.0` (composite / mavenLocal / GPR) |
| License | MIT |

## Phase status

| Phase | Scope | Status |
| --- | --- | --- |
| **1** | Scaffold + compileable port skeleton | Done (merged) |
| **2** | Rewire to slimefun4-neoforge BoundItem / BoundBlock / RecipeRegistry / guide (**CORE** `slimefun` namespace) | **This PR** |
| **3** | Addon Waves 1–3 + Mechanization discovery | Queued |

### Upstream dependency note

The original Fabric mod required **Slimefun Server Essentials** and Bukkit/plugin CMD IDs. **That protocol is not used here.** Phase 2 reads the live NeoForge core API instead.

## Phase 2 surface

- `NeoForgeCoreBridge` syncs CORE items, recipes, and guide item-groups into `SlimefunClientRegistry`
- BoundItem / BoundBlock metadata annotated on listings when `MinecraftItemBridge` bindings exist
- SSE bridge class retained only as a deprecated marker (`ServerEssentialsBridge.isActive() == false`)
- EMI/JEI/REI/Jade/Cloth remain detect-only stubs

## Build

Checkout [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) as a sibling (`../slimefun4-neoforge`) or pass `-Pslimefun.path=...`:

```bash
./gradlew build
# or
./gradlew build -Pslimefun.path=/path/to/slimefun4-neoforge
```

CI checks out the core repo into `./slimefun4-neoforge` for the composite build.

## Attribution

Port based on JustAHuman-xD's SlimefunEssentials (MIT). NeoForge adaptation by ImAZEre.
