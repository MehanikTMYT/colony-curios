# PORT_NOTES_26_1_2 — Minecolonies Curios Compat 1.0.0

Project: "Minecolonies Curios Compat" (GitHub `pcbzzz/colony-curios`,
Modrinth `a2L4DP7Y`, author `pcbzzz`, **Unlicense**)
Port of: colony-curios 1.0.0 (MC 1.20.1, Forge 47.3.0, Curios 5.8.0+1.20.1, Java 17)
To: Minecraft 26.1.2, NeoForge 26.1.2.81+ (compiled against 26.1.2.122), Java 25,
Curios API `15.0.0+26.1.2`, MineColonies (local port `1.1.1397-26.1.2`, `/root/home/forks/MineColonies`).

Status: **ported**; branch `port/26.1`; repo `/root/home/forks/colony-curios` (NL).
Toolchain: ModDevGradle `net.neoforged.moddev` 2.0.144, Gradle 9.2.1 wrapper — the
proven Colony-Build-Mode add-on pattern for 26.1.2.

## 1. Legal / audit summary

- License declared upstream: **Unlicense** (`gradle.properties: mod_license=Unlicense`,
  and the same value published on Modrinth). Public domain declaration →
  copy/modify/rename/redistribute without restrictions; attribution notice preserved
  anyway in `LICENSE` and `PORT_NOTES`/`SOURCE_PROVENANCE`. See `LICENSE_AUDIT.md`.
- `FORGE.LICENSE.txt` in the upstream tree is stock Forge-MDK boilerplate describing
  Forge itself (LGPL 2.1); it has no bearing on this mod's own terms and was dropped
  from the port branch (retained verbatim in the `main` snapshot).
- The addon introduces no assets; the only data file is a 1-item item tag.

## 2. What the addon actually is

Micro-addon, three functional pieces:

1. `data/curios/tags/item/head.json` — puts `minecolonies:build_goggles` into the
   Curios `head` slot's item tag (data-driven equippability, the same mechanic
   verified in-game by the ColonyLink port for its wand in Curios 9.x→15.x).
2. `BuildGoggleMixin` — injects into
   `com.minecolonies.core.client.render.worldevent.ColonyBlueprintRenderer$BuildGoggles#isEnabled(WorldEventContext)`
   at `RETURN`, cancellable: when the vanilla rule says no (nothing in the armor
   head slot), it asks Curios whether the goggles are currently equipped
   (`CuriosApi.getCuriosInventory(ctx.clientPlayer) → isEquipped(ModItems.buildGoggles)`)
   and forces the rule on.
3. Empty entrypoint class (`colony_curios`), no events/config — everything else is
   vanilla MineColonies' render rules pipeline.

## 3. Why this is safe against duplicate implementations

- Checked our local MineColonies 26.1.2 port: **no** Curios integration exists
  (`grep -ri curios src/main/java` → only the word "curiosity" in story text;
  no curios API usage, no curios gradle dependency). The vanilla-path check
  (`EquipmentSlot.HEAD`) is deliberately untouched — MineColonies keeps working
  without Curios; the addon only *widens* the check client-side. No MineColonies/
  ColonialSuite/CharacterAndWardrobe file was modified.
- Checked FI/NL/PL forks: no existing colony-curios port (FI: 5 repos; NL: no
  `colony-curios` directory; PL: no match).

## 4. Source-to-target API delta (verified against real sources)

| Upstream (1.20.1) | 26.1.2 equivalent | Verified where |
|---|---|---|
| Forge `mods.toml` | `neoforge.mods.toml`, `javafml` + `loaderVersion=[4,)`, `[[dependencies.<id>]]` with `type=`; `[[mixins]]` at loader level | proven pattern (Colony-Build-Mode / ColonyLink / EMI ports) |
| Forge entrypoint `@Mod` empty ctor | `(IEventBus, ModContainer)` ctor — still supported shape | Colony-Build-Mode mod class (compiles + boots on 26.1.2.122) |
| Mixin refmap (`colony_curios.refmap.json`) | dropped: NeoForge 26.1.2 ports ship no refmap (mojmap at runtime) | EMI 26.1.2 mixins.json, jadecolonies-style configs |
| mixin `compatibilityLevel=JAVA_17` | `JAVA_21` (JDK 25 toolchain; the proven 26.1.2 combo keeps the mixin parser conservative) | Colony-Build-Mode mixins.json |
| `mixins` section for client-class mixin | moved entry to `client` section — the target class only loads on the physical client, keeps dedicated-server boot clean | same reason as Colony-Build-Mode `WindowBuilderResModuleMixin` |
| `data/curios/tags/items/head.json` | `data/curios/tags/item/head.json` (MC renamed item-tag directory) | NeoForm transform tree of MC 26.1.2 (`tags/item/hanging_signs.json` etc.) |
| Curios 5.x `CuriosApi.getCuriosInventory`, `ICuriosItemHandler.isEquipped(Item)` | same signatures in Curios 15.0.0+26.1.2 | `javap` of the published `curios-neoforge:15.0.0+26.1.2:api` artifact |
| MineColonies `ColonyBlueprintRenderer$BuildGoggles.isEnabled(WorldEventContext)` | identical shape in our port (rule runs per frame; no rule-active → caches cleared) | `/root/home/forks/MineColonies` `ColonyBlueprintRenderer.java` (454) + `renderBlueprints` |
| Forge Gradle stack / `loader_version_range=[47,)` | NeoForge `26.1.2.122`, `neo_version_range=[26.1.2.81,)`, MDG 2.0.144 | proven port stack |
| `minecolonies_version_range=[1.20.1-1.1.117-RELEASE,)` | `[1.1.1397-26.1.2,)` (our local port artifact; ModItems/BlueprintRenderer APIs unchanged) | local MineColonies port jar |

Curios dependency builds are published upstream at
https://maven.theillusivec4.top/ — `top.theillusivec4.curios:curios-neoforge:15.0.0+26.1.2`
(`:api` classifier at compileOnly, full jar at runtimeOnly for dev runs). No local
curios fork required.

## 5. Behavioral surfaces that must work for QA to count

- **Goggles in Curios head slot → outlines render.** Original implementation of the
  outline renderer is per-frame (`isEnabled` is called every frame in
  `renderBlueprints`), so slot-swap, unequip, death and relogin re-evaluate
  automatically; the blueprint/box caches are cleared while no rule is active and
  rebuilt on the next frame with them active (`CACHE_RESET_RANGE` logic unchanged —
  upstream has the same rebuild semantics as 1.20.1).
- **Goggles in vanilla helmet slot → outlines still render** (original rule path,
  untouched).
- **Goggles removed / death / relogin** → outlines stop immediately (rule returns
  false last frame → caches cleared, same as the vanilla-path behavior).
- Server-side: the mod registers nothing server-side; mixin is client-section only;
  dedicated server must boot clean with the required deps present.

## 6. Deviations from the original (non-API)

- `README.txt` (stock MDK text) → replaced by `README.md`.
- `pack.mcmeta` dropped — proven 26.1.2 add-on template doesn't ship one
  (Colony-Build-Mode QA'd in this shape).
- Addon version: `1.0.0-26.1.2.1` (upstream version + port tag, same scheme as other
  26.1.2 ports).
