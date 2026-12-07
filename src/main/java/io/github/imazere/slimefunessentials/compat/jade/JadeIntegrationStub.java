package io.github.imazere.slimefunessentials.compat.jade;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Jade hook stub. Known NeoForge 26.3 artifact: jade 26.3.5+neoforge (Modrinth).
 * Upstream used Jade for Slimefun block tooltips via SSE; Phase 2 will use BoundBlock data.
 */
public final class JadeIntegrationStub {
    private JadeIntegrationStub() {}

    public static void initIfPresent() {
        if (!CompatUtils.isJadeLoaded()) {
            return;
        }
        SlimefunEssentials.LOGGER.info(
                "Jade detected — block tooltip stub only (no API wiring in Phase 1)");
    }
}
