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
| Mod version | **0.4.0** |
| Core dependency | `io.github.imazere.slimefun:slimefun:0.1.0` (composite / mavenLocal / GPR) |
| Bound* textures | [slimefun-resourcepack v0.1.1](https://github.com/ImAZEre/slimefun-resourcepack/releases/tag/v0.1.1) (built-in pack) |
| License | MIT |

## Phase status

| Phase | Scope | Status |
| --- | --- | --- |
| **1** | Scaffold + compileable port skeleton | Done |
| **2** | CORE BoundItem / BoundBlock / RecipeRegistry / guide | Done |
| **3** | Addon Waves 1–3 + Mechanization catalog bridges | Done |
| **4** | Real EMI/JEI/REI + Jade + Cloth/Mod Menu + Bound* textures | **This release (0.4.0)** |

### Upstream dependency note

The original Fabric mod required **Slimefun Server Essentials** and Bukkit/plugin CMD IDs. **That protocol is not used here.** Discovery reads the live NeoForge `SlimefunApi` instead. Block tooltips use Bound* registry / `MachineBlock` (no MBP).

## 0.4.0 client surface

- **EMI / JEI / REI** — real plugins from catalog bridges (`compileOnly` deps; EMI uses local API stubs until a NeoForge 26.3 EMI artifact exists). Chance (`%n%id`) and entity (`@entity` / `@baby_*`) ingredient forms are interpreted where APIs allow (EMI first).
- **Jade** — Bound* tooltips via registry / `MachineBlock` + `serversideRep` (no SSE placed-block map).
- **Cloth Config + NeoForge Mod Menu** — `IConfigScreenFactory` screen with `recipe_features`, `block_features`, `addons`, `auto_toggle_addons`, visual toggles.
- **Bound* textures** — built-in pack finder embeds [slimefun-resourcepack v0.1.1](https://github.com/ImAZEre/slimefun-resourcepack/releases/tag/v0.1.1) art under NeoForge Bound* IDs (Gradle `fetchBoundTextures`).

## Build

Checkout [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) as a sibling (`../slimefun4-neoforge`) or pass `-Pslimefun.path=...`:

```bash
./gradlew build
# or
./gradlew build -Pslimefun.path=/path/to/slimefun4-neoforge
```

Optional: compile against a real EMI jar with `-Pemi.jar=/path/to/emi-neoforge.jar`.

CI checks out the core repo into `./slimefun4-neoforge` for the composite build and downloads the resource pack during `fetchBoundTextures`.

## Attribution

Port based on JustAHuman-xD's SlimefunEssentials (MIT). NeoForge adaptation by ImAZEre. Bound* art from slimefun-resourcepack (SF4 CC BY-SA base where mapped — see pack `ATTRIBUTION.md`).
