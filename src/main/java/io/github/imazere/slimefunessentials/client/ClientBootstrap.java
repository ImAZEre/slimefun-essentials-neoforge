package io.github.imazere.slimefunessentials.client;

import io.github.imazere.slimefunessentials.SlimefunEssentials;

/** Client-only bootstrap invoked from {@code FMLClientSetupEvent}. */
public final class ClientBootstrap {
    private ClientBootstrap() {}

    public static void init() {
        SlimefunClientRegistry.loadPhase1Placeholders();
        ItemListing.logListing();
        RecipeListing.logListing();
        SlimefunEssentials.LOGGER.info(
                "Client bootstrap ready: {} items, {} recipes, {} categories (Phase 1 placeholders)",
                ItemListing.count(),
                RecipeListing.count(),
                SlimefunClientRegistry.categories().size());
    }
}
