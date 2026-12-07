package io.github.imazere.slimefunessentials.bridge;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Phase 2 CORE-only facade over {@link NeoForgeCatalogBridge}.
 *
 * <p>Prefer {@link NeoForgeCatalogBridge} with {@link CatalogScope#CORE_AND_ADDONS} for Phase 3+.
 */
public final class NeoForgeCoreBridge {
    public static final String CORE_NAMESPACE = "slimefun";

    private NeoForgeCoreBridge() {}

    public static boolean isCoreModAvailable() {
        return CompatUtils.isSlimefunNeoForgeLoaded() && Slimefun.isLoaded();
    }

    public static SyncResult syncFromLoadedMod() {
        return NeoForgeCatalogBridge.syncFromLoadedMod(CatalogScope.CORE_ONLY);
    }

    public static SyncResult syncFromApi(SlimefunApi api, MinecraftItemBridge itemBridge) {
        return NeoForgeCatalogBridge.syncFromApi(api, itemBridge, CatalogScope.CORE_ONLY);
    }

    public static boolean isCoreId(SlimefunItemId id) {
        return id != null && CORE_NAMESPACE.equals(id.namespace());
    }

    public record SyncResult(
            boolean available, int itemCount, int recipeCount, int guideGroupCount, String reason) {
        public static SyncResult unavailable(String reason) {
            return new SyncResult(false, 0, 0, 0, reason);
        }
    }
}
