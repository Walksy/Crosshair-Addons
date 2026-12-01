package walksy.crosshairaddons;

import main.walksy.lib.api.hud.HudElement;
import main.walksy.lib.core.hud.HudSpace;
import main.walksy.lib.core.render.WLGraphics2D;
import net.minecraft.client.Minecraft;

import java.util.List;

public final class AddonHud implements HudElement {
    private static final String ENVIRONMENT_BLEND = "Environment Blend";

    private final HudElement element;
    private final List<String> options;

    AddonHud(final HudElement element, final String iconKey) {
        this.element = element;
        this.options = List.of(iconKey, ENVIRONMENT_BLEND);
    }

    @Override
    public void render(final WLGraphics2D graphics, final float x, final float y, final float scale, final boolean editing) {
        // Without a world the HUD editor draws its own uncentered reference crosshair, so only follow the real one
        final Minecraft client = Minecraft.getInstance();
        final HudSpace space = CrosshairCenter.enabled() && client.player != null && client.level != null ? this.space() : null;
        if (space == null) {
            this.element.render(graphics, x, y, scale, editing);
            return;
        }
        // Only shift on the axes where this icon is anchored to the screen center
        final float dx = space.anchorX() == 0.5f ? CrosshairCenter.offsetX() : 0f;
        final float dy = space.anchorY() == 0.5f ? CrosshairCenter.offsetY() : 0f;
        this.element.render(graphics, x + dx, y + dy, scale, editing);
    }

    private HudSpace space() {
        for (final HudSpace space : CrosshairAddons.addonSpaces()) {
            if (space.element() == this) {
                return space;
            }
        }
        return null;
    }

    @Override
    public float width(final float scale) {
        return this.element.width(scale);
    }

    @Override
    public float height(final float scale) {
        return this.element.height(scale);
    }

    @Override
    public float scaleStep() {
        return this.element.scaleStep();
    }

    public boolean snapScale() {
        return true;
    }

    public List<String> hudOptions() {
        return this.options;
    }

    @Override
    public boolean visible() {
        return this.element.visible();
    }

    @Override
    public float defaultOffsetX() {
        return this.element.defaultOffsetX();
    }

    @Override
    public float defaultOffsetY() {
        return this.element.defaultOffsetY();
    }
}
