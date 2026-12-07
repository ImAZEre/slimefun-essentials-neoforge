package io.github.imazere.slimefunessentials.compat.rei;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.SlimefunClientRegistry;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/** REI stub fed by Phase 3 catalog counts (no REI API compile dep). */
public final class ReiIntegrationStub {
    private ReiIntegrationStub() {}

    public static void initIfPresent() {
        if (!CompatUtils.isReiLoaded()) {
            return;
        }
        SlimefunEssentials.LOGGER.info(
                "REI detected — display stub: {} items / {} recipes ready for plugin wiring",
                SlimefunClientRegistry.itemCount(),
                SlimefunClientRegistry.recipeCount());
    }
}
