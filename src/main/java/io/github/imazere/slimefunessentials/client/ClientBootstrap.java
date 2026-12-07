package io.github.imazere.slimefunessentials.client;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.bridge.CatalogScope;
import io.github.imazere.slimefunessentials.bridge.NeoForgeCatalogBridge;
import io.github.imazere.slimefunessentials.bridge.NeoForgeCoreBridge;
import io.github.imazere.slimefunessentials.bridge.ServerEssentialsBridge;
import io.github.imazere.slimefunessentials.config.ModConfig;

/** Client-only bootstrap invoked from {@code FMLClientSetupEvent}. */
public final class ClientBootstrap {
    private ClientBootstrap() {}

    public static void init() {
        if (ModConfig.autoToggleAddons()) {
            ModConfig.applyAutoToggleAddons();
        }
        NeoForgeCoreBridge.SyncResult sync =
                NeoForgeCatalogBridge.syncFromLoadedMod(CatalogScope.CORE_AND_ADDONS);
        if (!sync.available()) {
            SlimefunClientRegistry.reset();
            SlimefunEssentials.LOGGER.warn(
                    "Client catalog empty (catalog sync unavailable: {})", sync.reason());
        }
        ItemListing.logListing();
        RecipeListing.logListing();
        ServerEssentialsBridge.logDeprecated();
        SlimefunEssentials.LOGGER.info(
                "Client bootstrap ready (CORE+addons, config addons={}): available={}, items={}, recipes={}, categories={}",
                ModConfig.getAddons(),
                sync.available(),
                ItemListing.count(),
                RecipeListing.count(),
                SlimefunClientRegistry.categories().size());
    }
}
