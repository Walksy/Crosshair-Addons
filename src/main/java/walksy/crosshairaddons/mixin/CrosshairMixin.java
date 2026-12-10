package walksy.crosshairaddons.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import walksy.crosshairaddons.CrosshairCenter;

@Mixin(Hud.class)
public abstract class CrosshairMixin {

    @WrapMethod(method = "extractCrosshair")
    private void crosshairaddons$centerCrosshair(final GuiGraphicsExtractor graphics, final DeltaTracker deltaTracker, final Operation<Void> original) {
        final boolean whole = CrosshairCenter.enabled();
        if (!whole && !CrosshairCenter.moveAttackIndicatorOnly()) {
            original.call(graphics, deltaTracker);
            return;
        }
        graphics.pose().pushMatrix();
        if (whole) {
            graphics.pose().translate(CrosshairCenter.offsetX(), CrosshairCenter.offsetY());
        }
        try {
            original.call(graphics, deltaTracker);
        } finally {
            graphics.pose().popMatrix();
        }
    }

    // Centered Crosshair places the crosshair sprite itself but leaves the attack indicator behind, so move only the
    // indicator, which vanilla draws right after reading the attack indicator option
    @Inject(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;attackIndicator()Lnet/minecraft/client/OptionInstance;"))
    private void crosshairaddons$followCenteredCrosshair(final GuiGraphicsExtractor graphics, final DeltaTracker deltaTracker, final CallbackInfo ci) {
        if (CrosshairCenter.moveAttackIndicatorOnly()) {
            graphics.pose().translate(CrosshairCenter.offsetX(), CrosshairCenter.offsetY());
        }
    }
}
