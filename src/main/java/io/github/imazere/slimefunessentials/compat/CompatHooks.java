package io.github.imazere.slimefunessentials.compat;

import java.util.ArrayList;
import java.util.List;

import net.neoforged.fml.ModContainer;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.compat.cloth.ClothConfigIntegration;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Optional companion detection + Cloth/ModMenu registration.
 *
 * <p>EMI / JEI / REI / Jade plugins self-register via their annotations when those mods are
 * installed; this class only logs presence and wires Cloth Config's NeoForge config screen.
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

    public static void init(ModContainer container) {
        ClothConfigIntegration.register(container);
        SlimefunEssentials.LOGGER.info(
                "Compat ready ({}); recipe viewers / Jade self-register when installed",
                describePresent());
    }
}
