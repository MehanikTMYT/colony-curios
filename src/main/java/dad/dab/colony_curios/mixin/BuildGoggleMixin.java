package dad.dab.colony_curios.mixin;

/*
 * PROVENANCE (per_SRC = src/main/java/dad/dab/colony_curios/mixin/BuildGoggleMixin.java):
 *   Import of the original Unlicense-licensed source from
 *   github.com/pcbzzz/colony-curios (commit d5561b831dca6faa46c63a3d238664dc410f2d44,
 *   "Initial Commit", 2024-08-02). See SOURCE_PROVENANCE.md.
 *
 * 26.1.2 differences from the original: none in the injection plan.
 *   - Injection target `ColonyBlueprintRenderer$BuildGoggles.isEnabled` still exists
 *     with the same shape in our local MineColonies 26.1.2 port (verified in
 *     /root/home/forks/MineColonies, see PORT_NOTES_26_1_2.md).
 *   - Curios API: `CuriosApi.getCuriosInventory(LivingEntity)` -> Optional<ICuriosItemHandler>
 *     and `ICuriosItemHandler.isEquipped(Item)` both still exist in Curios 15.0.0+26.1.2
 *     (verified against the published API jar).
 *   - The mixin is declared in the "client" section of colony_curios.mixins.json
 *     because the target class only exists on the client (see PORT_NOTES).
 */

import com.minecolonies.api.items.ModItems;
import com.minecolonies.core.client.render.worldevent.WorldEventContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import top.theillusivec4.curios.api.CuriosApi;

@Mixin(targets = "com.minecolonies.core.client.render.worldevent.ColonyBlueprintRenderer$BuildGoggles")
public class BuildGoggleMixin {

    @Inject(method = "isEnabled", at = @At("RETURN"), cancellable = true)
    public void isEnabled(WorldEventContext ctx, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue()) {
            CuriosApi.getCuriosInventory(ctx.clientPlayer).ifPresent(inv -> {
                if (inv.isEquipped(ModItems.buildGoggles)) {
                    cir.setReturnValue(true);
                }
            });
        }
    }
}
