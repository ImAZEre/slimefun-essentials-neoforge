package io.github.imazere.slimefunessentials;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

import io.github.imazere.slimefunessentials.bridge.ServerEssentialsBridge;
import io.github.imazere.slimefunessentials.client.ClientBootstrap;
import io.github.imazere.slimefunessentials.compat.CompatHooks;

/**
 * Client-only entry (physical client). Keeps client bootstrap off the dedicated server.
 */
@Mod(value = SlimefunEssentials.MOD_ID, dist = Dist.CLIENT)
public class SlimefunEssentialsClient {
    public SlimefunEssentialsClient(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::onClientSetup);
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ClientBootstrap.init();
            CompatHooks.initStubs();
            ServerEssentialsBridge.logPhase1Status();
        });
    }
}
