package io.github.imazere.slimefunessentials.client;

import io.github.imazere.slimefunessentials.SlimefunEssentials;

/** Convenience listing API for Phase 1 recipe stubs. */
public final class RecipeListing {
    private RecipeListing() {}

    public static int count() {
        return SlimefunClientRegistry.recipeCount();
    }

    public static void logListing() {
        for (SlimefunRecipeEntry entry : SlimefunClientRegistry.recipes()) {
            SlimefunEssentials.LOGGER.debug(
                    "SF recipe stub: category={} result={} inputs={}",
                    entry.categoryId(),
                    entry.resultId(),
                    entry.inputIds());
        }
    }
}
