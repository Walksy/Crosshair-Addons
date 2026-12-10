package walksy.crosshairaddons;

import com.mojang.blaze3d.platform.Window;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import walksy.crosshairaddons.config.CrosshairAddonsConfig;


public final class CrosshairCenter {
    private static final int CROSSHAIR_SIZE = 15;
    private static final boolean CENTERED_CROSSHAIR_LOADED = FabricLoader.getInstance().isModLoaded("centered-crosshair");

    private CrosshairCenter() {
    }


    public static boolean deferToOtherMod() {
        return CENTERED_CROSSHAIR_LOADED;
    }

    public static boolean enabled() {
        return CrosshairAddonsConfig.modEnabled && CrosshairAddonsConfig.centerCrosshair && !CENTERED_CROSSHAIR_LOADED;
    }

    public static boolean moveAttackIndicatorOnly() {
        return CrosshairAddonsConfig.modEnabled && CENTERED_CROSSHAIR_LOADED;
    }

    public static boolean iconsShifted() {
        return CrosshairAddonsConfig.modEnabled && (CENTERED_CROSSHAIR_LOADED || CrosshairAddonsConfig.centerCrosshair);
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
        final double vanillaStart = (guiSize - CROSSHAIR_SIZE) / 2;
        if (CENTERED_CROSSHAIR_LOADED) {
            final float scale = (float) guiScale;
            final float center = (screenPixels / scale) / 2f;
            final float start = Math.round((center - CROSSHAIR_SIZE / 2f) * 4) / 4f;
            return (float) (start - vanillaStart);
        }
        final double centeredStart = (screenPixels - CROSSHAIR_SIZE * guiScale) / 2.0;
        return (float) (Math.round(centeredStart - vanillaStart * guiScale) / guiScale);
    }
}
