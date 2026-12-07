package dev.emi.emi.api.render;

import net.minecraft.client.gui.GuiGraphicsExtractor;

/** Compile-time stub for EMI renderables (icons / stacks). */
public interface EmiRenderable {
    void render(GuiGraphicsExtractor draw, int x, int y, float delta);
}
