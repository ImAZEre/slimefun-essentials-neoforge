package io.github.imazere.slimefunessentials.client;

import io.github.imazere.slimefunessentials.SlimefunEssentials;

/** Convenience listing API for Phase 1 item stubs. */
public final class ItemListing {
    private ItemListing() {}

    public static int count() {
        return SlimefunClientRegistry.itemCount();
    }

    public static void logListing() {
        for (SlimefunItemEntry entry : SlimefunClientRegistry.items()) {
            SlimefunEssentials.LOGGER.debug(
                    "SF item stub: {} ({}) -> {}", entry.id(), entry.displayName(), entry.vanillaItemId());
        }
    }
}
