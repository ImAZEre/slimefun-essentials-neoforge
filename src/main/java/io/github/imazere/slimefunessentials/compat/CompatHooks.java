package io.github.imazere.slimefunessentials.compat;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.compat.cloth.ClothConfigStub;
import io.github.imazere.slimefunessentials.compat.emi.EmiIntegrationStub;
import io.github.imazere.slimefunessentials.compat.jade.JadeIntegrationStub;
import io.github.imazere.slimefunessentials.compat.jei.JeiIntegrationStub;
import io.github.imazere.slimefunessentials.compat.rei.ReiIntegrationStub;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Optional companion stubs. Phase 1 does not compile against EMI/JEI/REI/Jade/Cloth APIs —
 * only detects presence and logs. Wire real plugins in later phases when deps are pinned.
 */
public final class CompatHooks {
    private CompatHooks() {}

    public static String describePresent() {
        List<String> present = new ArrayList<>();
        if (CompatUtils.isEmiLoaded()) {
            present.add("emi");
        }
        if (CompatUtils.isJeiLoaded()) {
            present.add("jei");
        }
        if (CompatUtils.isReiLoaded()) {
            present.add("rei");
        }
        if (CompatUtils.isJadeLoaded()) {
            present.add("jade");
        }
        if (CompatUtils.isClothConfigLoaded()) {
            present.add("cloth_config");
        }
        if (CompatUtils.isSlimefunNeoForgeLoaded()) {
            present.add("slimefun");
        }
        return present.isEmpty() ? "none" : String.join(",", present);
    }

    public static void initStubs() {
        EmiIntegrationStub.initIfPresent();
        JeiIntegrationStub.initIfPresent();
        ReiIntegrationStub.initIfPresent();
        JadeIntegrationStub.initIfPresent();
        ClothConfigStub.initIfPresent();
        SlimefunEssentials.LOGGER.info("Compat stubs initialized ({})", describePresent());
    }
}
