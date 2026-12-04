package walksy.crosshairaddons.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import walksy.crosshairaddons.CrosshairCenter;

@Mixin(Hud.class)
public abstract class CrosshairMixin {

    @WrapMethod(method = "extractCrosshair")
    private void crosshairaddons$centerCrosshair(final GuiGraphicsExtractor graphics, final DeltaTracker deltaTracker, final Operation<Void> original) {
        if (!CrosshairCenter.enabled()) {
            original.call(graphics, deltaTracker);
            return;
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(CrosshairCenter.offsetX(), CrosshairCenter.offsetY());
        try {
            original.call(graphics, deltaTracker);
        } finally {
            graphics.pose().popMatrix();
        }
    }
}
