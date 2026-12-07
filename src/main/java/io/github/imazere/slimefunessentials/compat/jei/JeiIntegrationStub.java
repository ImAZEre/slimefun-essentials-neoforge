package io.github.imazere.slimefunessentials.compat.jei;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.SlimefunClientRegistry;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/** JEI stub fed by Phase 3 catalog counts (no JEI API compile dep). */
public final class JeiIntegrationStub {
    private JeiIntegrationStub() {}

    public static void initIfPresent() {
        if (!CompatUtils.isJeiLoaded()) {
            return;
        }
        SlimefunEssentials.LOGGER.info(
                "JEI detected — category stub: {} items / {} recipes ready for plugin wiring",
                SlimefunClientRegistry.itemCount(),
                SlimefunClientRegistry.recipeCount());
    }
}
