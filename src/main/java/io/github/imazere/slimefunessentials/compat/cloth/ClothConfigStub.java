package io.github.imazere.slimefunessentials.compat.cloth;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Cloth Config stub. Known NeoForge 26.3 artifact: cloth-config-neoforge 26.3.161.
 * JSON config still loads via {@link io.github.imazere.slimefunessentials.config.ModConfig};
 * GUI screen wiring is deferred.
 */
public final class ClothConfigStub {
    private ClothConfigStub() {}

    public static void initIfPresent() {
        if (!CompatUtils.isClothConfigLoaded()) {
            return;
        }
        SlimefunEssentials.LOGGER.info(
                "Cloth Config detected — config screen stub only (JSON config still active)");
    }
}
