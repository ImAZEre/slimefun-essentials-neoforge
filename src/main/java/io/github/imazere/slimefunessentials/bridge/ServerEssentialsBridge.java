package io.github.imazere.slimefunessentials.bridge;

import io.github.imazere.slimefunessentials.SlimefunEssentials;

/**
 * Documents the upstream Fabric dependency on Slimefun Server Essentials (Bukkit plugin).
 *
 * <p>Original SlimefunEssentials received S2C payloads for items, recipe categories, recipe
 * displays, component types, and loading state, keyed by plugin CustomModelData / Slimefun IDs.
 *
 * <p><b>Phase 1:</b> this bridge is intentionally a no-op stub — no packet codecs, no plugin IDs.
 * <b>Phase 2:</b> replace with ImAZEre slimefun4-neoforge BoundItem / BoundBlock / RecipeRegistry
 * discovery (CORE catalog only first).
 */
public final class ServerEssentialsBridge {
    public static final String UPSTREAM_DEPENDENCY = "Slimefun Server Essentials (Bukkit plugin)";
    public static final String PHASE2_TARGET = "ImAZEre/slimefun4-neoforge BoundItem/BoundBlock/RecipeRegistry";

    private ServerEssentialsBridge() {}

    public static boolean isActive() {
        return false;
    }

    public static void logPhase1Status() {
        SlimefunEssentials.LOGGER.warn(
                "Phase 1: {} protocol NOT wired. Upstream Fabric relied on {}. Phase 2 will use {}.",
                SlimefunEssentials.MOD_ID,
                UPSTREAM_DEPENDENCY,
                PHASE2_TARGET);
    }
}
