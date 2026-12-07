package io.github.imazere.slimefunessentials.compat.emi;

import java.util.List;

import net.minecraft.resources.Identifier;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.SlimefunRecipeEntry;

/** Simple grid EMI recipe backed by the NeoForge catalog bridge. */
public final class SlimefunEmiRecipe implements EmiRecipe {
    private final SlimefunEmiCategory category;
    private final SlimefunRecipeEntry recipe;
    private final List<EmiIngredient> inputs;
    private final List<EmiStack> outputs;
    private final Identifier id;

    public SlimefunEmiRecipe(
            SlimefunEmiCategory category, SlimefunRecipeEntry recipe, EmiIdInterpreter interpreter, int index) {
        this.category = category;
        this.recipe = recipe;
        this.inputs = List.copyOf(interpreter.inputsOf(recipe));
        this.outputs = List.copyOf(interpreter.outputsOf(recipe));
        this.id = SlimefunEssentials.id(
                "emi/" + sanitize(recipe.categoryId()) + "/" + sanitize(recipe.resultId()) + "/" + index);
    }

    @Override
    public EmiRecipeCategory getCategory() {
        return category;
    }

    @Override
    public Identifier getId() {
        return id;
    }

    @Override
    public List<EmiIngredient> getInputs() {
        return inputs;
    }

    @Override
    public List<EmiStack> getOutputs() {
        return outputs;
    }

    @Override
    public int getDisplayWidth() {
        return 144;
    }

    @Override
    public int getDisplayHeight() {
        int rows = Math.max(1, (inputs.size() + 2) / 3);
        return 18 + rows * 18 + 28;
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {
        int i = 0;
        for (EmiIngredient input : inputs) {
            int x = (i % 3) * 18;
            int y = (i / 3) * 18;
            widgets.addSlot(input, x, y).drawBack(true);
            i++;
        }
        int outY = ((Math.max(inputs.size(), 1) + 2) / 3) * 18 + 10;
        for (int o = 0; o < outputs.size(); o++) {
            widgets.addSlot(outputs.get(o), 90 + o * 20, outY).recipeContext(this).drawBack(true);
        }
    }

    private static String sanitize(String value) {
        return value.toLowerCase().replace(':', '_').replace('|', '_').replace('%', '_').replace('@', '_');
    }
}
