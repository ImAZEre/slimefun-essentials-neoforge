package dev.emi.emi.api.widget;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.stack.EmiIngredient;

/** Compile-time stub for EMI widget holders (slot layout). */
public interface WidgetHolder {
    SlotWidget addSlot(EmiIngredient ingredient, int x, int y);

    interface SlotWidget {
        SlotWidget large(boolean large);

        SlotWidget drawBack(boolean drawBack);

        SlotWidget recipeContext(EmiRecipe recipe);
    }
}
