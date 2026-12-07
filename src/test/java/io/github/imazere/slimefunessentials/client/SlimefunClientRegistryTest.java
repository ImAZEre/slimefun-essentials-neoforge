package io.github.imazere.slimefunessentials.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class SlimefunClientRegistryTest {
    @AfterEach
    void tearDown() {
        SlimefunClientRegistry.reset();
    }

    @Test
    void phase1PlaceholdersPopulateListings() {
        SlimefunClientRegistry.loadPhase1Placeholders();
        assertEquals(2, ItemListing.count());
        assertEquals(1, RecipeListing.count());
        assertTrue(SlimefunClientRegistry.findItem("slimefun:phase1_marker").isPresent());
        assertTrue(SlimefunClientRegistry.categories().contains("slimefun:enhanced_crafting_table"));
    }

    @Test
    void tickConversionUsesSfRate() {
        SlimefunClientRegistry.setSfTicksPerSecond(2);
        assertEquals(20, SlimefunClientRegistry.toTicks(2));
        assertEquals(2, SlimefunClientRegistry.toSfTicks(20));
    }
}
