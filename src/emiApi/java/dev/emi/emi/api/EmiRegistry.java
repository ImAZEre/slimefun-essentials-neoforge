package dev.emi.emi.api;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import net.minecraft.world.item.crafting.RecipeManager;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.Comparison;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;

/** Compile-time stub for EMI's recipe registry API (26.3 Identifier-era). */
public interface EmiRegistry {
    RecipeManager getRecipeManager();

    void addCategory(EmiRecipeCategory category);

    void addWorkstation(EmiRecipeCategory category, EmiIngredient workstation);

    void addRecipe(EmiRecipe recipe);

    void removeRecipes(Predicate<EmiRecipe> predicate);

    void addDeferredRecipes(Consumer<Consumer<EmiRecipe>> consumer);

    void addEmiStack(EmiStack stack);

    void removeEmiStacks(Predicate<EmiStack> predicate);

    boolean isStackDisabled(EmiIngredient ingredient);

    void setDefaultComparison(Object key, Function<Comparison, Comparison> comparison);

    default void setDefaultComparison(Object key, Comparison comparison) {
        setDefaultComparison(key, existing -> comparison);
    }

    default void setDefaultComparison(EmiStack stack, Comparison comparison) {
        setDefaultComparison((Object) stack, comparison);
    }
}
