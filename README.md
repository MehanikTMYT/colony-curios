# Minecolonies Curios Compat — Minecraft 26.1.2 port

Port of [pcbzzz/colony-curios](https://github.com/pcbzzz/colony-curios)
("Minecolonies Curios Compat", [Modrinth `a2L4DP7Y`](https://modrinth.com/mod/colony-curios),
Unlicense) to **Minecraft 26.1.2 / NeoForge 26.1.2.81+ (built against 26.1.2.122),
Java 25, Curios API 15.0.0+26.1.2**, against our local MineColonies 26.1.2 port
(`1.1.1397-26.1.2`).

## What it does

- Adds `minecolonies:build_goggles` to the Curios `head` item tag, so the
  Builder's Goggles can be worn in the Curios head slot.
- Mixes into `ColonyBlueprintRenderer$BuildGoggles.isEnabled` (client) so the
  building outlines keep rendering while the goggles are worn in the Curios
  slot instead of the vanilla helmet slot.

## Layout

| Branch | Content |
|---|---|
| `main` | unmodified import of the upstream repository (single upstream commit `d5561b83`, 2024-08-02) |
| `port/26.1` | the 26.1.2 port (this branch, see `PORT_NOTES_26_1_2.md`) |

## Building

Requires the local MineColonies 26.1.2 build next to this repo
(`../MineColonies/build/libs/minecolonies-1.1.1397-26.1.2.jar`, proven
port-infra layout, see `build.gradle`). qa:

- `./gradlew build` — build the jar (`build/libs/colony-curios-26.1.2-1.0.0-26.1.2.1.jar`)
- `./gradlew runServer` / `./gradlew runClient` — dev-run QA

## License

Unlicense (see `LICENSE`). Original author: pcbzzz.
