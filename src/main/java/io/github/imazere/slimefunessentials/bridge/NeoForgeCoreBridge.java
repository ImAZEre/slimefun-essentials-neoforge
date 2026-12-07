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
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Phase 2 bridge: fills the client item/recipe/guide registries from
 * {@link SlimefunApi} + BoundItem/BoundBlock ({@link MinecraftItemBridge}) for the
 * <b>CORE</b> {@code slimefun} namespace only.
 *
 * <p>Replaces the upstream Fabric reliance on Slimefun Server Essentials / Bukkit plugin IDs.
 * Addon namespaces are deferred to Phase 3.
 */
public final class NeoForgeCoreBridge {
    public static final String CORE_NAMESPACE = "slimefun";

    private NeoForgeCoreBridge() {}

    public static boolean isCoreModAvailable() {
        return CompatUtils.isSlimefunNeoForgeLoaded() && slimefunModLoaded();
    }

    private static boolean slimefunModLoaded() {
        return Slimefun.isLoaded();
    }

    /**
     * Sync from the live loaded Slimefun mod. No-op (with log) when core is absent.
     */
    public static SyncResult syncFromLoadedMod() {
        if (!CompatUtils.isSlimefunNeoForgeLoaded()) {
            SlimefunEssentials.LOGGER.warn(
                    "Phase 2: slimefun core mod not loaded — client catalog left empty (no SSE fallback)");
            SlimefunClientRegistry.reset();
            return SyncResult.unavailable("slimefun mod not loaded");
        }
        if (!Slimefun.isLoaded()) {
            SlimefunEssentials.LOGGER.warn("Phase 2: Slimefun instance not constructed yet");
            SlimefunClientRegistry.reset();
            return SyncResult.unavailable("Slimefun instance missing");
        }
        return syncFromApi(Slimefun.api(), Slimefun.getInstance().itemBridge());
    }

    /**
     * Sync CORE catalog into {@link SlimefunClientRegistry} from an API snapshot.
     * {@code itemBridge} may be {@code null} (tests / unbound items → vanilla id fallback).
     */
    public static SyncResult syncFromApi(SlimefunApi api, MinecraftItemBridge itemBridge) {
        Objects.requireNonNull(api, "api");
        SlimefunClientRegistry.reset();

        int items = 0;
        for (SlimefunItem item : api.items().all()) {
            if (!isCoreId(item.getId())) {
                continue;
            }
            SlimefunClientRegistry.putItem(toItemEntry(item, itemBridge));
            items++;
        }

        int recipes = 0;
        for (SlimefunRecipe recipe : api.recipes().recipes()) {
            if (!isCoreId(recipe.result())) {
                continue;
            }
            SlimefunClientRegistry.putRecipe(toRecipeEntry(recipe));
            recipes++;
        }

        int groups = 0;
        for (ItemGroup group : api.guide().itemGroups().all()) {
            if (!isCoreId(group.id())) {
                continue;
            }
            SlimefunClientRegistry.putCategory(group.id().toString());
            groups++;
        }

        SyncResult result = new SyncResult(true, items, recipes, groups, null);
        SlimefunEssentials.LOGGER.info(
                "Phase 2 core bridge synced: items={}, recipes={}, guideGroups={} (namespace={})",
                items,
                recipes,
                groups,
                CORE_NAMESPACE);
        return result;
    }

    public static boolean isCoreId(SlimefunItemId id) {
        return id != null && CORE_NAMESPACE.equals(id.namespace());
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
            // Deferred holder may not be resolved outside a full game; keep a stable fallback.
            return "slimefun:" + id.path();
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

    public record SyncResult(
            boolean available, int itemCount, int recipeCount, int guideGroupCount, String reason) {
        public static SyncResult unavailable(String reason) {
            return new SyncResult(false, 0, 0, 0, reason);
        }
    }
}
