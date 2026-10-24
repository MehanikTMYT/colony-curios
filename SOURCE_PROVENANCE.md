# Source provenance — Minecolonies Curios Compat

resolved_on: 2026-10-24

## Upstream resolution

| Field | Value |
|---|---|
| resolved | YES (source-level) |
| resolution_method | GitHub repository main branch, imported commit-by-commit as an unmodified snapshot |
| modrinth_project | `a2L4DP7Y` (slug `colony-curios`), source_url confirmed there |
| canonical_repo | https://github.com/pcbzzz/colony-curios |
| vcs_host | github.com |
| upstream HEAD | `d5561b831dca6faa46c63a3d238664dc410f2d44` ("Initial Commit", author `bae` <73325521+pcbzzz@users.noreply.github.com>, 2024-08-02T21:06:03Z), tree `abb6649d47f23cff6a859157562353a46e59b6df` |
| import_artifact | GitHub main-branch tarball `https://github.com/pcbzzz/colony-curios/archive/refs/heads/main.tar.gz`, sha256 `86a96ad419b6f698b3bf94140aa0767102343d979dc150ef7bd381a9d23fd21a` |
| released_artifact (for cross-check) | Modrinth version `xVp1ozGa`, file `colony_curios-1.0.0.jar`, sha1 `a78348d50703fd8da63c78299055792a33c6e3f0`, sha512 `e26403730ee86ab4023e3c797d57115a9e3b4c73c3e0c4736a33fc27fb7026630210baff89b2f8cdb2a43e9a8dcd6e848e324abcb44d633eba1628c726bfa85d` |
| source_minecraft_versions | 1.20.1 (Modrinth also lists 1.20.2–1.20.6 for the same jar) |
| source_loaders | Forge (47.3.0 MDK), Curios `5.8.0+1.20.1`, MineColonies range `[1.20.1-1.1.117-RELEASE,)` |
| local_import_commit | `/root/home/forks/colony-curios` (NL), branch `main`, commit `1252fc1` — byte-exact import of the tarball |

The upstream project has exactly one commit and no tags; the repository equals the
released 1.0.0 source. Upstream snapshot is kept on branch `main` of the local
repo; this port branch is `port/26.1` and never rewrites the snapshot history.

## Where the original behavior was verified against our stack

Every MineColonies/Curios symbol the addon touches was checked before porting:

| Upstream symbol (1.20.1) | Our 26.1.2 equivalent | Verified where |
|---|---|---|
| `com.minecolonies.core.client.render.worldevent.ColonyBlueprintRenderer` | same class, same layout; inner class `BuildGoggles` implements `IRenderBlueprintRule` with `isEnabled(final WorldEventContext)` | `/root/home/forks/MineColonies` src, `ColonyBlueprintRenderer.java` line 454 |
| `ColonyBlueprintRenderer.BuildGoggles.isEnabled(ctx)` checking `ctx.clientPlayer.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.buildGoggles)` | identical (vanilla-armor check only) | same file |
| `com.minecolonies.core.client.render.worldevent.WorldEventContext` (client-side context passed to rules, owns `clientPlayer`) | same class/bad-access (extends structurize `WorldRenderMacros`) | same repo + mavenLocal `structurize:0.0.1-26.1.2` |
| `com.minecolonies.api.items.ModItems.buildGoggles` | same field, registered as `minecolonies:build_goggles` | `ModItemsInitializer.java:151` |
| blueprint render loop calling `rule.isEnabled(ctx)` every frame | identical (per-frame evaluation, cache invalidated when no rule is active) | `renderBlueprints(...)`, `ColonyBlueprintRenderer.java` |
| `top.theillusivec4.curios.api.CuriosApi.getCuriosInventory(LivingEntity) -> Optional<ICuriosItemHandler>` | same method (Curios 15.0.0+26.1.2, API jar javap) | pack-libs / maven artifact |
| `ICuriosItemHandler.isEquipped(Item)` → `boolean` pregate | same default method | same artifact |
| Curios item tag `curios:head` | unchanged tag id, data path renamed by MC: `data/curios/tags/items/head.json` → `data/curios/tags/item/head.json` | MC 26.1.2 datapack layout (`tags/item` proven by NeoForm transform in Domum-Ornamentum build tree; curios' own data ships `tags/entity_type`, the same modern naming) |

## Component-level provenance

| Port component | Original per_SRC | Rewrite type |
|---|---|---|
| `dad/dab/colony_curios/ColonyCurios.java` | `src/main/java/dad/dab/colony_curios/ColonyCurios.java` | verbatim behavior; constructor form `(IEventBus, ModContainer)` replaces the empty implicit constructor (NeoForge 26.1.2 entrypoint shape, proven by Colony-Build-Mode) |
| `dad/dab/colony_curios/mixin/BuildGoggleMixin.java` | `src/main/java/dad/dab/colony_curios/mixin/BuildGoggleMixin.java` | verbatim (targets, injector plan, API calls unchanged); provenance header added |
| `src/main/resources/META-INF/neoforge.mods.toml` | `src/main/resources/META-INF/mods.toml` | rewritten for NeoForge 26.1.2 (static literal values, `neoforge`/`minecraft`/`minecolonies`/`curios` dependencies, [[mixins]] entry); license value (Unlicense), mod id, ordering intents preserved |
| `colony_curios.mixins.json` | `colony_curios.mixins.json` | mixin moved from `mixins` → `client` section (client-only target class), `compatibilityLevel` 17 → 21 (proven combo), refmap entry dropped (NeoForge 26.1.2 ports carry no refmap) |
| `src/main/resources/data/curios/tags/item/head.json` | `src/main/resources/data/curios/tags/items/head.json` | MC 26.x tag-directory rename (`tags/items` → `tags/item`), same values |
| `build.gradle` / `gradle.properties` / `settings.gradle` / wrapper | same upstream files | rewritten for the local 26.1.2 toolchain (ModDevGradle 2.0.144, gradle 9.2.1, Java 25 toolchain, proven port-infra dependency set incl. Curios 15.0.0+26.1.2) |
| `README.txt` → `README.md` | — | replaced (upstream file was the stock Forge MDK readme) |
| `FORGE.LICENSE.txt` | removed | upstream Forge-MDK boilerplate that describes Forge itself (LGPL), not this project; kept in `main` snapshot for fidelity, no longer shipped with the port sources |
| `src/main/resources/pack.mcmeta` | removed | the proven 26.1.2 add-on template (Colony-Build-Mode) ships mods without pack.mcmeta |

Nothing was stubbed, no behavior invented. The whole functional delta of the
port fits in the table above.
