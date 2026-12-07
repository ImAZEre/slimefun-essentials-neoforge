package io.github.imazere.slimefunessentials.utils;

import net.neoforged.fml.ModList;

/** Optional companion mod detection (NeoForge {@link ModList}). */
public final class CompatUtils {
    private CompatUtils() {}

    public static boolean isModLoaded(String id) {
        return ModList.get().isLoaded(id);
    }

    public static boolean isClothConfigLoaded() {
        return isModLoaded("cloth_config") || isModLoaded("cloth-config") || isModLoaded("cloth-config2");
    }

    public static boolean isRecipeModLoaded() {
        return isEmiLoaded() || isReiLoaded() || isJeiLoaded();
    }

    public static boolean isBlockFeatureModLoaded() {
        // NeoForge Bound* textures replace Fabric MBP; Jade remains the overlay companion.
        return isJadeLoaded();
    }

    public static boolean isEmiLoaded() {
        return isModLoaded("emi");
    }

    public static boolean isReiLoaded() {
        return isModLoaded("roughlyenoughitems");
    }

    public static boolean isJeiLoaded() {
        return isModLoaded("jei");
    }

    public static boolean isJadeLoaded() {
        return isModLoaded("jade");
    }

    public static boolean isSlimefunNeoForgeLoaded() {
        return isModLoaded("slimefun");
    }
}
