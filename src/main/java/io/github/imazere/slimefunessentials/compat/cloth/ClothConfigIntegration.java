package io.github.imazere.slimefunessentials.compat.cloth;

import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Registers a NeoForge config screen factory (Mod Menu equivalent on NeoForge) when Cloth Config is
 * present.
 */
public final class ClothConfigIntegration {
    private ClothConfigIntegration() {}

    public static void register(ModContainer container) {
        if (!CompatUtils.isClothConfigLoaded()) {
            return;
        }
        container.registerExtensionPoint(
                IConfigScreenFactory.class, (modContainer, parent) -> ConfigScreen.build(parent));
        SlimefunEssentials.LOGGER.info("Cloth Config screen registered (NeoForge IConfigScreenFactory / Mod Menu)");
    }
}
