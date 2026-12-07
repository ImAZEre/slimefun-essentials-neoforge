package io.github.imazere.slimefunessentials.compat.jei;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.CatalogStacks;
import io.github.imazere.slimefunessentials.client.SlimefunClientRegistry;
import io.github.imazere.slimefunessentials.client.SlimefunRecipeEntry;
import io.github.imazere.slimefunessentials.config.ModConfig;

@JeiPlugin
public final class JeiIntegration implements IModPlugin {
    private final Map<String, SlimefunJeiCategory> categories = new HashMap<>();

    @Override
    public Identifier getPluginUid() {
        return Identifier.fromNamespaceAndPath(SlimefunEssentials.MOD_ID, "jei");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        if (!ModConfig.recipeFeatures()) {
            return;
        }
        categories.clear();
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
        for (String categoryId : SlimefunClientRegistry.categories()) {
            ItemStack icon = CatalogStacks.categoryIcon(categoryId);
            SlimefunJeiCategory category = new SlimefunJeiCategory(guiHelper, categoryId, icon);
            categories.put(categoryId.toLowerCase(Locale.ROOT), category);
            registration.addRecipeCategories(category);
        }
        // Also create categories for recipe types not present as guide groups.
        for (SlimefunRecipeEntry recipe : SlimefunClientRegistry.recipes()) {
            String key = recipe.categoryId().toLowerCase(Locale.ROOT);
            if (!categories.containsKey(key)) {
                ItemStack icon = CatalogStacks.categoryIcon(recipe.categoryId());
                SlimefunJeiCategory category = new SlimefunJeiCategory(guiHelper, recipe.categoryId(), icon);
                categories.put(key, category);
                registration.addRecipeCategories(category);
            }
        }
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        if (!ModConfig.recipeFeatures()) {
            return;
        }
        Map<String, List<SlimefunRecipeEntry>> byCategory = new HashMap<>();
        for (SlimefunRecipeEntry recipe : SlimefunClientRegistry.recipes()) {
            byCategory
                    .computeIfAbsent(recipe.categoryId().toLowerCase(Locale.ROOT), k -> new ArrayList<>())
                    .add(recipe);
        }
        for (Map.Entry<String, List<SlimefunRecipeEntry>> entry : byCategory.entrySet()) {
            SlimefunJeiCategory category = categories.get(entry.getKey());
            if (category != null) {
                registration.addRecipes(category.getRecipeType(), entry.getValue());
            }
        }
        SlimefunEssentials.LOGGER.info(
                "JEI registered {} recipe categories / {} recipes",
                categories.size(),
                SlimefunClientRegistry.recipeCount());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        if (!ModConfig.recipeFeatures()) {
            return;
        }
        for (Map.Entry<String, SlimefunJeiCategory> entry : categories.entrySet()) {
            ItemStack icon = CatalogStacks.categoryIcon(entry.getKey());
            if (!icon.isEmpty()) {
                registration.addRecipeCatalyst(icon, entry.getValue().getRecipeType());
            }
        }
    }
}
