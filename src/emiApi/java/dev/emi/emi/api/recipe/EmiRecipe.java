package dev.emi.emi.api.recipe;

import java.util.List;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeHolder;

import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;

/** Compile-time stub for EMI recipes. */
public interface EmiRecipe {
    EmiRecipeCategory getCategory();

    Identifier getId();

    List<EmiIngredient> getInputs();

    default List<EmiIngredient> getCatalysts() {
        return List.of();
    }

    List<EmiStack> getOutputs();

    int getDisplayWidth();

    int getDisplayHeight();

    void addWidgets(WidgetHolder widgets);

    default boolean supportsRecipeTree() {
        return true;
    }

    default boolean hideCraftable() {
        return false;
    }

    default RecipeHolder<?> getBackingRecipe() {
        return null;
    }
}
