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
| Mod version | **0.3.0** |
| Core dependency | `io.github.imazere.slimefun:slimefun:0.1.0` (composite / mavenLocal / GPR) |
| License | MIT |

## Phase status

| Phase | Scope | Status |
| --- | --- | --- |
| **1** | Scaffold + compileable port skeleton | Done (merged) |
| **2** | CORE BoundItem / BoundBlock / RecipeRegistry / guide (`slimefun` namespace) | Done (merged) |
| **3** | Addon Waves 1–3 + Mechanization discovery + EMI/Jade catalog stubs | **This PR** |

### Upstream dependency note

The original Fabric mod required **Slimefun Server Essentials** and Bukkit/plugin CMD IDs. **That protocol is not used here.** Discovery reads the live NeoForge `SlimefunApi` instead.

## Phase 3 surface

- `NeoForgeCatalogBridge` syncs items/recipes/guide groups with `CatalogScope` (`CORE_ONLY`, `ADDONS_ONLY`, `CORE_AND_ADDONS`)
- `AddonNamespaces` allowlists Waves 1–3 + Mechanization (26 addon mod ids)
- Client bootstrap defaults to `CORE_AND_ADDONS`
- `TexturePaths` exposes pack placeholder probe paths for items/blocks (no vendored art)
- EMI/JEI/REI/Jade stubs consume live catalog counts / BoundBlock listings
- `NeoForgeCoreBridge` remains a CORE-only facade for Phase 2 callers/tests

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
