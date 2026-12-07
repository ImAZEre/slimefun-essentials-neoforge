package io.github.imazere.slimefunessentials.compat.jei;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * JEI hook stub. Known NeoForge 26.3 artifact: {@code mezz.jei:jei-26.3-neoforge:31.25.0.136}.
 * Phase 1 only detects load; no IModPlugin registration yet.
 */
public final class JeiIntegrationStub {
    private JeiIntegrationStub() {}

    public static void initIfPresent() {
        if (!CompatUtils.isJeiLoaded()) {
            return;
        }
        SlimefunEssentials.LOGGER.info(
                "JEI detected — category plugin stub only (no API wiring in Phase 1)");
    }
}
