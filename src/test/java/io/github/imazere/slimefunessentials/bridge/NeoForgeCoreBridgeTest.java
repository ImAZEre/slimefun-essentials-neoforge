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

class NeoForgeCoreBridgeTest {
    @AfterEach
    void tearDown() {
        SlimefunClientRegistry.reset();
    }

    @Test
    void syncFromDefaultApiImportsCoreOnly() {
        SlimefunApi api = SlimefunApi.createDefault();
        api.items()
                .register(new SlimefunItem(
                        SlimefunItemId.parse("infinityexpansion:void_ingot"), "Void Ingot"));
        api.guide()
                .itemGroups()
                .register(ItemGroup.builder(SlimefunItemId.parse("infinityexpansion:guide"))
                        .displayName("Infinity")
                        .build());

        NeoForgeCoreBridge.SyncResult result = NeoForgeCoreBridge.syncFromApi(api, null);

        assertTrue(result.available());
        assertTrue(result.itemCount() > 0);
        assertTrue(result.recipeCount() >= 0);
        assertTrue(result.guideGroupCount() > 0);
        assertTrue(SlimefunClientRegistry.findItem("infinityexpansion:void_ingot").isEmpty());
        assertFalse(SlimefunClientRegistry.categories().contains("infinityexpansion:guide"));
        assertTrue(
                SlimefunClientRegistry.items().stream()
                        .allMatch(e -> e.id().startsWith("slimefun:")));
    }

    @Test
    void syncRegistersCoreRecipeListing() {
        SlimefunApi api = SlimefunApi.createDefault();
        SlimefunItemId marker = SlimefunItemId.parse("slimefun:bridge_marker_test");
        SlimefunItemId dust = SlimefunItemId.parse("slimefun:bridge_dust_test");
        api.items().register(new SlimefunItem(marker, "Marker"));
        api.items().register(new SlimefunItem(dust, "Dust"));
        api.recipes()
                .register(SlimefunRecipe.ofIngredients(
                        marker,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofVanilla("minecraft:cobblestone"),
                        RecipeIngredient.ofSlimefun(dust)));

        NeoForgeCoreBridge.SyncResult result = NeoForgeCoreBridge.syncFromApi(api, null);

        assertTrue(result.recipeCount() >= 1);
        assertTrue(SlimefunClientRegistry.findItem(marker.toString()).isPresent());
        assertEquals(
                1,
                (int)
                        SlimefunClientRegistry.recipes().stream()
                                .filter(r -> marker.toString().equals(r.resultId()))
                                .count());
    }

    @Test
    void isCoreIdFiltersNamespace() {
        assertTrue(NeoForgeCoreBridge.isCoreId(SlimefunItemId.parse("slimefun:foo")));
        assertFalse(NeoForgeCoreBridge.isCoreId(SlimefunItemId.parse("mechanization:bar")));
    }
}
