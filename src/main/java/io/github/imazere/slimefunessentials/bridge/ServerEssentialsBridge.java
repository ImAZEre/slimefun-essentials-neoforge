package io.github.imazere.slimefunessentials.bridge;

import io.github.imazere.slimefunessentials.SlimefunEssentials;

/**
 * Legacy documentation for the upstream Fabric dependency on Slimefun Server Essentials.
 *
 * <p><b>Phase 2+:</b> catalog discovery is handled by {@link NeoForgeCoreBridge} against
 * ImAZEre slimefun4-neoforge. This class remains only as a historical marker — it never activates.
 */
public final class ServerEssentialsBridge {
    public static final String UPSTREAM_DEPENDENCY = "Slimefun Server Essentials (Bukkit plugin)";
    public static final String REPLACEMENT = NeoForgeCoreBridge.class.getSimpleName();

    private ServerEssentialsBridge() {}

    /** Always false — SSE protocol is not implemented on NeoForge. */
    public static boolean isActive() {
        return false;
    }

    public static void logDeprecated() {
        SlimefunEssentials.LOGGER.info(
                "SSE / plugin CMD bridge retired. Upstream Fabric used {}; NeoForge uses {} (CORE namespace only).",
                UPSTREAM_DEPENDENCY,
                REPLACEMENT);
    }
}
