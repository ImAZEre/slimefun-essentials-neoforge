package io.github.imazere.slimefunessentials.client;

import java.util.Objects;

/**
 * Lightweight client-side Slimefun item listing entry.
 *
 * <p>Phase 1 stores id + display name + optional vanilla item id string. Phase 2 will attach
 * real {@code ItemStack} / BoundItem data from slimefun4-neoforge.
 */
public record SlimefunItemEntry(String id, String displayName, String vanillaItemId) {
    public SlimefunItemEntry {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        vanillaItemId = vanillaItemId == null ? "minecraft:air" : vanillaItemId;
    }

    public static SlimefunItemEntry of(String id, String displayName, String vanillaItemId) {
        return new SlimefunItemEntry(id, displayName, vanillaItemId);
    }
}
