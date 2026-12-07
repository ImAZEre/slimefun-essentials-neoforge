package io.github.imazere.slimefunessentials.compat.rei;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * REI hook stub. Known NeoForge 26.3 artifact: RoughlyEnoughItems-neoforge 26.3.823.
 * Phase 1 only detects load; no category/display plugins yet.
 */
public final class ReiIntegrationStub {
    private ReiIntegrationStub() {}

    public static void initIfPresent() {
        if (!CompatUtils.isReiLoaded()) {
            return;
        }
        SlimefunEssentials.LOGGER.info(
                "REI detected — display plugin stub only (no API wiring in Phase 1)");
    }
}
