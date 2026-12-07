package io.github.imazere.slimefunessentials.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class ModConfigTest {
    @Test
    void mapsConfigAddonNamesToNamespaces() {
        assertEquals("slimefun", ModConfig.toNamespace("Slimefun"));
        assertEquals("infinityexpansion", ModConfig.toNamespace("InfinityExpansion"));
        assertEquals("Slimefun", ModConfig.toConfigAddonName("slimefun"));
        assertEquals("InfinityExpansion", ModConfig.toConfigAddonName("infinityexpansion"));
    }

    @Test
    void addonEnablementRespectsList() {
        ModConfig.setAutoToggleAddons(false);
        ModConfig.setAddons(List.of("Slimefun", "ExoticGarden"));
        assertTrue(ModConfig.isAddonEnabled("slimefun"));
        assertTrue(ModConfig.isAddonEnabled("exoticgarden"));
        ModConfig.setAutoToggleAddons(true);
        ModConfig.setAddons(List.of("Slimefun", "InfinityExpansion"));
    }
}
