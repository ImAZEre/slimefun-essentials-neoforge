package io.github.imazere.slimefunessentials.compat.emi;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * EMI hook stub. NeoForge 26.3 EMI artifacts exist; Phase 1 does not compile against the API.
 * Full recipe category registration comes after Phase 2 registry wiring.
 */
public final class EmiIntegrationStub {
    private EmiIntegrationStub() {}

    public static void initIfPresent() {
        if (!CompatUtils.isEmiLoaded()) {
            return;
        }
        SlimefunEssentials.LOGGER.info(
                "EMI detected — recipe plugin stub only (no API wiring in Phase 1)");
    }
}
