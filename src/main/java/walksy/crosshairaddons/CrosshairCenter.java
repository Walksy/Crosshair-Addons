package walksy.crosshairaddons;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import walksy.crosshairaddons.config.CrosshairAddonsConfig;

/**
 * Vanilla places the 15px crosshair at {@code (guiSize - 15) / 2} in whole GUI units, which leaves it up to a GUI pixel
 * away from the real center of the window that the camera and raycast use. This works out the shift that moves it back
 * onto the center, snapped to whole screen pixels so the inverted crosshair stays crisp.
 */
public final class CrosshairCenter {
    private static final int CROSSHAIR_SIZE = 15;

    private CrosshairCenter() {
    }

    public static boolean enabled() {
        return CrosshairAddonsConfig.modEnabled && CrosshairAddonsConfig.centerCrosshair;
    }

    public static float offsetX() {
        final Window window = Minecraft.getInstance().getWindow();
        return offset(window.getWidth(), window.getGuiScaledWidth(), window.getGuiScale());
    }

    public static float offsetY() {
        final Window window = Minecraft.getInstance().getWindow();
        return offset(window.getHeight(), window.getGuiScaledHeight(), window.getGuiScale());
    }

    private static float offset(final int screenPixels, final int guiSize, final double guiScale) {
        final double vanillaStart = (guiSize - CROSSHAIR_SIZE) / 2 * guiScale;
        final double centeredStart = (screenPixels - CROSSHAIR_SIZE * guiScale) / 2.0;
        return (float) (Math.round(centeredStart - vanillaStart) / guiScale);
    }
}
