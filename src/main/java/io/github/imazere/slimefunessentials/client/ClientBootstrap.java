package io.github.imazere.slimefunessentials.client;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.bridge.NeoForgeCoreBridge;
import io.github.imazere.slimefunessentials.bridge.ServerEssentialsBridge;

/** Client-only bootstrap invoked from {@code FMLClientSetupEvent}. */
public final class ClientBootstrap {
    private ClientBootstrap() {}

    public static void init() {
        NeoForgeCoreBridge.SyncResult sync = NeoForgeCoreBridge.syncFromLoadedMod();
        if (!sync.available()) {
            SlimefunClientRegistry.reset();
            SlimefunEssentials.LOGGER.warn(
                    "Client catalog empty (core sync unavailable: {})", sync.reason());
        }
        ItemListing.logListing();
        RecipeListing.logListing();
        ServerEssentialsBridge.logDeprecated();
        SlimefunEssentials.LOGGER.info(
                "Client bootstrap ready: available={}, items={}, recipes={}, categories={}",
                sync.available(),
                ItemListing.count(),
                RecipeListing.count(),
                SlimefunClientRegistry.categories().size());
    }
}
