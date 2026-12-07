package io.github.imazere.slimefunessentials.bridge;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBinding;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.SlimefunClientRegistry;
import io.github.imazere.slimefunessentials.client.SlimefunItemEntry;
import io.github.imazere.slimefunessentials.client.SlimefunRecipeEntry;
import io.github.imazere.slimefunessentials.config.ModConfig;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Syncs SlimefunApi catalogs into the client registry for CORE and/or known addon namespaces.
 *
 * <p>Phase 3 default scope is {@link CatalogScope#CORE_AND_ADDONS} (Waves 1–3 + Mechanization).
 */
public final class NeoForgeCatalogBridge {
    private NeoForgeCatalogBridge() {}

    public static NeoForgeCoreBridge.SyncResult syncFromLoadedMod(CatalogScope scope) {
        Objects.requireNonNull(scope, "scope");
        if (!CompatUtils.isSlimefunNeoForgeLoaded()) {
            SlimefunEssentials.LOGGER.warn(
                    "Catalog bridge: slimefun core mod not loaded — client catalog left empty");
            SlimefunClientRegistry.reset();
            return NeoForgeCoreBridge.SyncResult.unavailable("slimefun mod not loaded");
        }
        if (!Slimefun.isLoaded()) {
            SlimefunEssentials.LOGGER.warn("Catalog bridge: Slimefun instance not constructed yet");
            SlimefunClientRegistry.reset();
            return NeoForgeCoreBridge.SyncResult.unavailable("Slimefun instance missing");
        }
        return syncFromApi(Slimefun.api(), Slimefun.getInstance().itemBridge(), scope);
    }

    public static NeoForgeCoreBridge.SyncResult syncFromApi(
            SlimefunApi api, MinecraftItemBridge itemBridge, CatalogScope scope) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(scope, "scope");
        SlimefunClientRegistry.reset();

        int items = 0;
        int addonItems = 0;
        for (SlimefunItem item : api.items().all()) {
            if (!accepts(scope, item.getId())) {
                continue;
            }
            SlimefunClientRegistry.putItem(toItemEntry(item, itemBridge));
            items++;
            if (AddonNamespaces.isAddon(item.getId())) {
                addonItems++;
            }
        }

        int recipes = 0;
        int addonRecipes = 0;
        for (SlimefunRecipe recipe : api.recipes().recipes()) {
            if (!accepts(scope, recipe.result())) {
                continue;
            }
            SlimefunClientRegistry.putRecipe(toRecipeEntry(recipe));
            recipes++;
            if (AddonNamespaces.isAddon(recipe.result())) {
                addonRecipes++;
            }
        }

        int groups = 0;
        for (ItemGroup group : api.guide().itemGroups().all()) {
            if (!accepts(scope, group.id())) {
                continue;
            }
            SlimefunClientRegistry.putCategory(group.id().toString());
            groups++;
        }

        NeoForgeCoreBridge.SyncResult result =
                new NeoForgeCoreBridge.SyncResult(true, items, recipes, groups, null);
        SlimefunEssentials.LOGGER.info(
                "Catalog bridge synced scope={}: items={} (addons={}), recipes={} (addons={}), guideGroups={}",
                scope,
                items,
                addonItems,
                recipes,
                addonRecipes,
                groups);
        return result;
    }

    /**
     * Scope allowlist always applies. When {@code auto_toggle_addons} is off, the Cloth addons list
     * further filters namespaces (manual curation). When on, discovered Wave/Mechanization namespaces
     * pass through after {@link ModConfig#applyAutoToggleAddons()} updates the list for the UI.
     */
    private static boolean accepts(CatalogScope scope, SlimefunItemId id) {
        if (!scope.accepts(id)) {
            return false;
        }
        if (ModConfig.autoToggleAddons()) {
            return true;
        }
        return ModConfig.isAddonEnabled(id.namespace());
    }

    private static SlimefunItemEntry toItemEntry(SlimefunItem item, MinecraftItemBridge itemBridge) {
        String vanilla = resolveVanillaItemId(item.getId(), itemBridge);
        String kind = bindingKind(item.getId(), itemBridge);
        String display = item.getDisplayName();
        if (kind != null) {
            display = display + " [" + kind + "]";
        }
        return SlimefunItemEntry.of(item.getId().toString(), display, vanilla);
    }

    private static String resolveVanillaItemId(SlimefunItemId id, MinecraftItemBridge itemBridge) {
        if (itemBridge == null) {
            return "minecraft:air";
        }
        Optional<MinecraftItemBinding> binding = itemBridge.get(id);
        if (binding.isEmpty()) {
            return "minecraft:air";
        }
        try {
            return binding.get().item().getId().toString();
        } catch (Exception e) {
            return id.namespace() + ":" + id.path();
        }
    }

    private static String bindingKind(SlimefunItemId id, MinecraftItemBridge itemBridge) {
        if (itemBridge == null) {
            return null;
        }
        return itemBridge
                .get(id)
                .map(b -> b.hasBlock() ? "BoundBlock" : "BoundItem")
                .orElse(null);
    }

    private static SlimefunRecipeEntry toRecipeEntry(SlimefunRecipe recipe) {
        List<String> inputs = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            inputs.add(formatIngredient(ingredient));
        }
        return SlimefunRecipeEntry.of(
                recipe.type().id(),
                recipe.result().toString(),
                inputs,
                null,
                null);
    }

    private static String formatIngredient(RecipeIngredient ingredient) {
        Optional<SlimefunItemId> sf = ingredient.slimefunId();
        Optional<String> vanilla = ingredient.vanillaItemId();
        if (sf.isPresent() && vanilla.isPresent()) {
            return sf.get() + "|" + vanilla.get();
        }
        if (sf.isPresent()) {
            return sf.get().toString();
        }
        return vanilla.orElse("minecraft:air");
    }
}
