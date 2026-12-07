package io.github.imazere.slimefunessentials.compat.emi;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.stack.EmiStack;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.CatalogStacks;
import io.github.imazere.slimefunessentials.client.SlimefunClientRegistry;
import io.github.imazere.slimefunessentials.client.SlimefunItemEntry;
import io.github.imazere.slimefunessentials.client.SlimefunRecipeEntry;
import io.github.imazere.slimefunessentials.config.ModConfig;

/**
 * Real EMI plugin registering Slimefun catalog recipes from NeoForge bridges.
 *
 * <p>Compiled against local EMI API stubs until EMI publishes a NeoForge 26.3 artifact; at runtime
 * EMI's own API classes are used when the mod is installed.
 */
@EmiEntrypoint
public final class EmiIntegration implements EmiPlugin {
    public static final EmiIdInterpreter INTERPRETER = new EmiIdInterpreter();

    @Override
    public void register(EmiRegistry registry) {
        if (!ModConfig.recipeFeatures()) {
            SlimefunEssentials.LOGGER.info("EMI plugin skipped (recipe_features=false)");
            return;
        }

        Map<String, SlimefunEmiCategory> categories = new HashMap<>();
        int recipes = 0;
        int index = 0;
        for (SlimefunRecipeEntry recipe : SlimefunClientRegistry.recipes()) {
            String categoryId = recipe.categoryId().toLowerCase(Locale.ROOT);
            SlimefunEmiCategory category = categories.get(categoryId);
            if (category == null) {
                ItemStack icon = CatalogStacks.categoryIcon(recipe.categoryId());
                EmiStack workstation = EmiStack.of(icon);
                Identifier id = Identifier.fromNamespaceAndPath(
                        SlimefunEssentials.MOD_ID, "category/" + sanitize(categoryId));
                category = new SlimefunEmiCategory(id, workstation);
                categories.put(categoryId, category);
                registry.addCategory(category);
                registry.addWorkstation(category, workstation);
            }
            registry.addRecipe(new SlimefunEmiRecipe(category, recipe, INTERPRETER, index++));
            recipes++;
        }

        int stacks = 0;
        for (SlimefunItemEntry item : SlimefunClientRegistry.items()) {
            ItemStack stack = CatalogStacks.stack(item.id());
            if (stack.isEmpty()) {
                stack = CatalogStacks.stack(item.vanillaItemId());
            }
            if (!stack.isEmpty()) {
                registry.addEmiStack(EmiStack.of(stack));
                stacks++;
            }
        }

        SlimefunEssentials.LOGGER.info(
                "EMI registered {} recipes across {} categories ({} item stacks)",
                recipes,
                categories.size(),
                stacks);
    }

    private static String sanitize(String value) {
        return value.replace(':', '/').replace('|', '_');
    }
}
