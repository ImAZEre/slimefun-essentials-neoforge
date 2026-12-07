package io.github.imazere.slimefunessentials.client;

import java.util.List;
import java.util.Objects;

/**
 * Lightweight recipe listing stub for Phase 1.
 *
 * <p>Full ingredient/result stacks and EMI/JEI/REI displays land in Phase 2 once BoundItem /
 * RecipeRegistry wiring replaces Slimefun Server Essentials payloads.
 */
public record SlimefunRecipeEntry(
        String categoryId,
        String resultId,
        List<String> inputIds,
        Integer energy,
        Integer ticks) {
    public SlimefunRecipeEntry {
        Objects.requireNonNull(categoryId, "categoryId");
        Objects.requireNonNull(resultId, "resultId");
        inputIds = inputIds == null ? List.of() : List.copyOf(inputIds);
    }

    public static SlimefunRecipeEntry of(
            String categoryId, String resultId, List<String> inputIds, Integer energy, Integer ticks) {
        return new SlimefunRecipeEntry(categoryId, resultId, inputIds, energy, ticks);
    }
}
