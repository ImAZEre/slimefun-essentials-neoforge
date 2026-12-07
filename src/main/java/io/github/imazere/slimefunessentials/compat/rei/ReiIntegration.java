package io.github.imazere.slimefunessentials.compat.rei;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.client.registry.entry.EntryRegistry;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.forge.REIPluginClient;

import net.minecraft.world.item.ItemStack;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.CatalogStacks;
import io.github.imazere.slimefunessentials.client.SlimefunClientRegistry;
import io.github.imazere.slimefunessentials.client.SlimefunItemEntry;
import io.github.imazere.slimefunessentials.client.SlimefunRecipeEntry;
import io.github.imazere.slimefunessentials.config.ModConfig;

@REIPluginClient
public final class ReiIntegration implements REIClientPlugin {
    private final Map<String, CategoryIdentifier<SlimefunReiDisplay>> categories = new HashMap<>();

    @Override
    public void registerEntries(EntryRegistry registry) {
        if (!ModConfig.recipeFeatures()) {
            return;
        }
        for (SlimefunItemEntry item : SlimefunClientRegistry.items()) {
            ItemStack stack = CatalogStacks.stack(item.id());
            if (stack.isEmpty()) {
                stack = CatalogStacks.stack(item.vanillaItemId());
            }
            if (!stack.isEmpty()) {
                registry.addEntry(EntryStacks.of(stack));
            }
        }
    }

    @Override
    public void registerCategories(CategoryRegistry registry) {
        if (!ModConfig.recipeFeatures()) {
            return;
        }
        categories.clear();
        for (SlimefunRecipeEntry recipe : SlimefunClientRegistry.recipes()) {
            String key = recipe.categoryId().toLowerCase(Locale.ROOT);
            if (categories.containsKey(key)) {
                continue;
            }
            CategoryIdentifier<SlimefunReiDisplay> id =
                    CategoryIdentifier.of(SlimefunEssentials.MOD_ID, sanitize(key));
            categories.put(key, id);
            ItemStack icon = CatalogStacks.categoryIcon(recipe.categoryId());
            registry.add(new SlimefunReiCategory(id, icon));
            registry.addWorkstations(id, EntryStacks.of(icon));
        }
    }

    @Override
    public void registerDisplays(DisplayRegistry registry) {
        if (!ModConfig.recipeFeatures()) {
            return;
        }
        int count = 0;
        for (SlimefunRecipeEntry recipe : SlimefunClientRegistry.recipes()) {
            CategoryIdentifier<SlimefunReiDisplay> id =
                    categories.get(recipe.categoryId().toLowerCase(Locale.ROOT));
            if (id == null) {
                continue;
            }
            registry.add(new SlimefunReiDisplay(id, recipe));
            count++;
        }
        SlimefunEssentials.LOGGER.info(
                "REI registered {} displays across {} categories", count, categories.size());
    }

    private static String sanitize(String value) {
        return value.replace(':', '_').replace('/', '_');
    }
}
