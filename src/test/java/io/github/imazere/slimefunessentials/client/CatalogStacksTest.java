package io.github.imazere.slimefunessentials.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CatalogStacksTest {
    @Test
    void parsesChanceAndEntityPrefixes() {
        CatalogStacks.ParsedId chance = CatalogStacks.parse("%0.25%slimefun:oil");
        assertEquals(0.25f, chance.chance(), 0.0001f);
        assertEquals("slimefun:oil", chance.itemId());
        assertFalse(chance.entity());

        CatalogStacks.ParsedId entity = CatalogStacks.parse("@zombie");
        assertTrue(entity.entity());
        assertFalse(entity.baby());
        assertEquals("minecraft:zombie", entity.itemId());

        CatalogStacks.ParsedId baby = CatalogStacks.parse("@baby_cow");
        assertTrue(baby.entity());
        assertTrue(baby.baby());
        assertEquals("minecraft:cow", baby.itemId());
    }

    @Test
    void prefersSlimefunSideOfDualListing() {
        CatalogStacks.ParsedId parsed = CatalogStacks.parse("slimefun:iron_dust|minecraft:gunpowder");
        assertEquals("slimefun:iron_dust", parsed.itemId());
    }

    @Test
    void texturePathsUsePackLayoutProbes() {
        assertEquals("slimefun:items/electric_furnace.json", TexturePaths.itemModel("slimefun:electric_furnace"));
        assertEquals(
                "slimefun:blockstates/electric_furnace.json",
                TexturePaths.blockstate("slimefun:electric_furnace"));
        assertTrue(TexturePaths.blockTexture("slimefun:electric_furnace").contains("textures/block/"));
    }
}
