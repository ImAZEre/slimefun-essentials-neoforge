package io.github.imazere.slimefunessentials.bridge;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

import io.github.imazere.slimefunessentials.client.SlimefunClientRegistry;
import io.github.imazere.slimefunessentials.client.TexturePaths;

class NeoForgeCatalogBridgeTest {
    @AfterEach
    void tearDown() {
        SlimefunClientRegistry.reset();
    }

    @Test
    void coreAndAddonsImportsAllowlistedNamespaces() {
        SlimefunApi api = SlimefunApi.createDefault();
        api.items()
                .register(new SlimefunItem(
                        SlimefunItemId.parse("infinityexpansion:void_ingot"), "Void Ingot"));
        api.items()
                .register(new SlimefunItem(
                        SlimefunItemId.parse("mechanization:alloy_furnace"), "Alloy Furnace"));
        api.items()
                .register(new SlimefunItem(
                        SlimefunItemId.parse("unknownaddon:secret"), "Secret"));
        api.guide()
                .itemGroups()
                .register(ItemGroup.builder(SlimefunItemId.parse("infinityexpansion:guide"))
                        .displayName("Infinity")
                        .build());
        api.guide()
                .itemGroups()
                .register(ItemGroup.builder(SlimefunItemId.parse("unknownaddon:guide"))
                        .displayName("Unknown")
                        .build());

        NeoForgeCoreBridge.SyncResult result =
                NeoForgeCatalogBridge.syncFromApi(api, null, CatalogScope.CORE_AND_ADDONS);

        assertTrue(result.available());
        assertTrue(SlimefunClientRegistry.findItem("infinityexpansion:void_ingot").isPresent());
        assertTrue(SlimefunClientRegistry.findItem("mechanization:alloy_furnace").isPresent());
        assertTrue(SlimefunClientRegistry.findItem("unknownaddon:secret").isEmpty());
        assertTrue(SlimefunClientRegistry.categories().contains("infinityexpansion:guide"));
        assertFalse(SlimefunClientRegistry.categories().contains("unknownaddon:guide"));
        assertTrue(
                SlimefunClientRegistry.items().stream()
                        .allMatch(e -> AddonNamespaces.isCoreOrAddon(SlimefunItemId.parse(e.id()))));
    }

    @Test
    void addonsOnlySkipsCoreNamespace() {
        SlimefunApi api = SlimefunApi.createDefault();
        SlimefunItemId core = SlimefunItemId.parse("slimefun:bridge_core_only");
        SlimefunItemId addon = SlimefunItemId.parse("exoticgarden:apple");
        api.items().register(new SlimefunItem(core, "Core Only"));
        api.items().register(new SlimefunItem(addon, "Apple"));

        NeoForgeCoreBridge.SyncResult result =
                NeoForgeCatalogBridge.syncFromApi(api, null, CatalogScope.ADDONS_ONLY);

        assertTrue(result.available());
        assertTrue(SlimefunClientRegistry.findItem(core.toString()).isEmpty());
        assertTrue(SlimefunClientRegistry.findItem(addon.toString()).isPresent());
        assertTrue(
                SlimefunClientRegistry.items().stream()
                        .noneMatch(e -> e.id().startsWith("slimefun:")));
    }

    @Test
    void addonRecipeAndTexturePaths() {
        SlimefunApi api = SlimefunApi.createDefault();
        SlimefunItemId resultId = SlimefunItemId.parse("dynatech:stardust");
        SlimefunItemId dust = SlimefunItemId.parse("dynatech:dust");
        api.items().register(new SlimefunItem(resultId, "Stardust"));
        api.items().register(new SlimefunItem(dust, "Dust"));
        api.recipes()
                .register(SlimefunRecipe.ofIngredients(
                        resultId,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofVanilla("minecraft:glowstone_dust"),
                        RecipeIngredient.ofSlimefun(dust)));

        NeoForgeCoreBridge.SyncResult result =
                NeoForgeCatalogBridge.syncFromApi(api, null, CatalogScope.CORE_AND_ADDONS);

        assertTrue(result.recipeCount() >= 1);
        assertEquals(
                1,
                (int)
                        SlimefunClientRegistry.recipes().stream()
                                .filter(r -> resultId.toString().equals(r.resultId()))
                                .count());
        assertEquals(
                "dynatech:textures/item/stardust.png",
                TexturePaths.itemTexture(resultId.toString()));
        assertEquals(
                "dynatech:textures/block/stardust.png",
                TexturePaths.blockTexture(resultId.toString()));
    }

    @Test
    void addonNamespacesCoverWavesAndMechanization() {
        assertTrue(AddonNamespaces.isAddon("infinityexpansion"));
        assertTrue(AddonNamespaces.isAddon("galactifun"));
        assertTrue(AddonNamespaces.isAddon("compressioncraft"));
        assertTrue(AddonNamespaces.isAddon("mechanization"));
        assertFalse(AddonNamespaces.isAddon("slimefun"));
        assertEquals(26, AddonNamespaces.allAddons().size());
    }
}
