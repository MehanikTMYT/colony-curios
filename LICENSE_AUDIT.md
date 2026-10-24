# Licence audit — Minecolonies Curios Compat

audited_on: 2026-10-24

## Declared licences

| Source | Statement |
|---|---|
| Upstream `gradle.properties` | `mod_license=Unlicense` (mod metadata), `mod_authors=pcbzzz` |
| Upstream `META-INF/mods.toml` | `license="${mod_license}"` expanded → Unlicense |
| Modrinth project page (`colony-curios`, id `a2L4DP7Y`) | `license.id = Unlicense` ("The Unlicense"), no license URL |
| FORGE.LICENSE.txt (upstream repo) | stock Forge-MDK file describing **Forge itself** (LGPL 2.1); explicitly not a licence of the mod code ("The LGPL is chosen specifically so that projects may depend on Forge features without being infected...") |

## Artifact identity

| Field | Value |
|---|---|
| GitHub repository | https://github.com/pcbzzz/colony-curios (public, 1 commit) |
| upstream HEAD | `d5561b831dca6faa46c63a3d238664dc410f2d44`, "Initial Commit", 2024-08-02 |
| Modrinth project | `a2L4DP7Y` (slug `colony-curios`), author `pcbz`, source_url points to the GitHub repo |
| Modrinth release | `xVp1ozGa`, `colony_curios-1.0.0.jar`, 6041 bytes, published 2024-08-02 |
| sha1 / sha512 of released artifact | `a78348d50703fd8da63c78299055792a33c6e3f0` / `e26403730ee86ab4023e3c797d57115a9e3b4c73c3e0c4736a33fc27fb7026630210baff89b2f8cdb2a43e9a8dcd6e848e324abcb44d633eba1628c726bfa85d` |
| Environment | client_only (Modrinth metadata) — the mixin operates on client classes; mods.toml keeps side=BOTH so the jar also loads on a dedicated server without error |

## Why the port clears the review

1. **Unlicense** is a full public-domain dedication: "Anyone is free to copy,
   modify, publish, use, compile, sell, or distribute this software, either in
   source code form or as a compiled binary, for any purpose". Copying,
   modifying and even renaming parts for our port is explicitly permitted with
   no attribution *requirement*. Attribution to pcbzzz is preserved anyway
   (see `LICENSE` and the mods.toml authors field).
2. Source-level port, not a decompile: the GitHub repo equals the released
   1.0.0 source (see SOURCE_PROVENANCE.md for hashes). Nothing was taken from
   third-party binaries except declared dependencies (MineColonies API, Curios API)
   used through their published interfaces.
3. No assets were copied; the only data file is the one-item Curios tag.
4. Upstream `FORGE.LICENSE.txt` is Forge's own licence attached to the Forge MDK
   boilerplate of the project, not a licence claiming the addon code. Keeping the
   folklore file in the port could cause confusion; it stays in the `main`
   snapshot only.

## Dependencies of the port (and their licences)

| Dependency | Licence | Usage |
|---|---|---|
| MineColonies (our local port, 1.1.1397-26.1.2) | upstream licence of the original project | compileOnly + runtime in dev runs |
| Curios API (15.0.0+26.1.2) | LGPL-2.1 (upstream IllusiveC4 declaration) | compileOnly (`:api` classifier) + runtime in dev runs |
| NeoForge 26.1.2.122 | LGPL-2.1 | platform |

## Open risks

None found. The Unlicense statement is consistent across the repo and Modrinth;
no contradicting declaration (like "All Rights Reserved") exists in this project.
