package walksy.crosshairaddons.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import walksy.crosshairaddons.CrosshairCenter;

@Mixin(Gui.class)
public abstract class CrosshairMixin {

    @WrapMethod(method = "renderCrosshair")
    private void crosshairaddons$centerCrosshair(final GuiGraphics graphics, final DeltaTracker deltaTracker, final Operation<Void> original) {
        if (!CrosshairCenter.enabled()) {
            original.call(graphics, deltaTracker);
            return;
        }
        graphics.pose().pushPose();
        graphics.pose().translate(CrosshairCenter.offsetX(), CrosshairCenter.offsetY(), 0.0F);
        try {
            original.call(graphics, deltaTracker);
        } finally {
            graphics.pose().popPose();
        }
    }
}
