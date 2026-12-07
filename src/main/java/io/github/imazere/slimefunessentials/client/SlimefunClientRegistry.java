package io.github.imazere.slimefunessentials.client;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Client-side registries for Slimefun items / recipes / categories.
 *
 * <p>Upstream Fabric filled these from Slimefun Server Essentials S2C payloads. Phase 1 keeps
 * in-memory stubs (including a tiny demo sample) so listing APIs compile and unit-test.
 */
public final class SlimefunClientRegistry {
    private static final Map<String, SlimefunItemEntry> ITEMS = new LinkedHashMap<>();
    private static final Map<String, SlimefunRecipeEntry> RECIPES = new LinkedHashMap<>();
    private static final Set<String> CATEGORIES = new LinkedHashSet<>();
    private static int sfTicksPerSecond = 2;

    private SlimefunClientRegistry() {}

    public static void reset() {
        ITEMS.clear();
        RECIPES.clear();
        CATEGORIES.clear();
        sfTicksPerSecond = 2;
    }

    /** Phase 1 demo data so item/recipe listing APIs are non-empty without SSE. */
    public static void loadPhase1Placeholders() {
        reset();
        putItem(SlimefunItemEntry.of("slimefun:phase1_marker", "Phase 1 Marker", "minecraft:slime_ball"));
        putItem(SlimefunItemEntry.of("slimefun:phase1_dust", "Phase 1 Dust", "minecraft:sugar"));
        putCategory("slimefun:enhanced_crafting_table");
        putRecipe(SlimefunRecipeEntry.of(
                "slimefun:enhanced_crafting_table",
                "slimefun:phase1_marker",
                List.of("minecraft:cobblestone", "slimefun:phase1_dust"),
                0,
                0));
    }

    public static void putItem(SlimefunItemEntry entry) {
        ITEMS.put(entry.id(), entry);
    }

    public static void putRecipe(SlimefunRecipeEntry entry) {
        RECIPES.put(entry.categoryId() + "/" + entry.resultId() + "/" + RECIPES.size(), entry);
        CATEGORIES.add(entry.categoryId());
    }

    public static void putCategory(String categoryId) {
        CATEGORIES.add(categoryId);
    }

    public static Collection<SlimefunItemEntry> items() {
        return Collections.unmodifiableCollection(ITEMS.values());
    }

    public static Collection<SlimefunRecipeEntry> recipes() {
        return Collections.unmodifiableCollection(RECIPES.values());
    }

    public static Set<String> categories() {
        return Collections.unmodifiableSet(CATEGORIES);
    }

    public static Optional<SlimefunItemEntry> findItem(String id) {
        return Optional.ofNullable(ITEMS.get(id));
    }

    public static int itemCount() {
        return ITEMS.size();
    }

    public static int recipeCount() {
        return RECIPES.size();
    }

    public static int sfTicksPerSecond() {
        return sfTicksPerSecond;
    }

    public static void setSfTicksPerSecond(int value) {
        sfTicksPerSecond = Math.max(1, value);
    }

    public static int toSfTicks(int ticks) {
        return ticks / (20 / sfTicksPerSecond);
    }

    public static int toTicks(int sfTicks) {
        return sfTicks * (20 / sfTicksPerSecond);
    }
}
