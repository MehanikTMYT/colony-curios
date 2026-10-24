package dad.dab.colony_curios;

/*
 * PROVENANCE (per_SRC = src/main/java/dad/dab/colony_curios/ColonyCurios.java):
 *   Import of the original Unlicense-licensed source from
 *   github.com/pcbzzz/colony-curios (commit d5561b831dca6faa46c63a3d238664dc410f2d44,
 *   "Initial Commit", 2024-08-02). See SOURCE_PROVENANCE.md.
 *
 * 26.1.2 differences from the original: entrypoint constructor form
 * (IEventBus, ModContainer) — the proven NeoForge 26.1.2 entrypoint shape
 * (mirrors Colony-Build-Mode); the original empty body stays empty.
 */

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(ColonyCurios.MOD_ID)
public class ColonyCurios {
    public static final String MOD_ID = "colony_curios";

    // No events or config are needed: the addon is a mixin + one data tag.
    public ColonyCurios(IEventBus modBus, ModContainer container) {
    }
}
