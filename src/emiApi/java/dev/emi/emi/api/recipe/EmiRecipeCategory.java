package dev.emi.emi.api.recipe;

import java.util.Comparator;
import java.util.List;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import dev.emi.emi.api.render.EmiRenderable;

/** Compile-time stub for EMI recipe categories. */
public class EmiRecipeCategory implements EmiRenderable {
    public Identifier id;
    public EmiRenderable icon;
    public EmiRenderable simplified;
    public Comparator<EmiRecipe> sorter;

    public EmiRecipeCategory(Identifier id, EmiRenderable icon) {
        this(id, icon, icon);
    }

    public EmiRecipeCategory(Identifier id, EmiRenderable icon, EmiRenderable simplified) {
        this(id, icon, simplified, null);
    }

    public EmiRecipeCategory(
            Identifier id, EmiRenderable icon, EmiRenderable simplified, Comparator<EmiRecipe> sorter) {
        this.id = id;
        this.icon = icon;
        this.simplified = simplified;
        this.sorter = sorter;
    }

    public Component getName() {
        return Component.literal(id == null ? "slimefun" : id.toString());
    }

    public Identifier getId() {
        return id;
    }

    @Override
    public void render(GuiGraphicsExtractor draw, int x, int y, float delta) {
        if (icon != null) {
            icon.render(draw, x, y, delta);
        }
    }

    public void renderSimplified(GuiGraphicsExtractor draw, int x, int y, float delta) {
        if (simplified != null) {
            simplified.render(draw, x, y, delta);
        }
    }

    public List<ClientTooltipComponent> getTooltip() {
        return List.of();
    }

    public Comparator<EmiRecipe> getSort() {
        return sorter;
    }
}
