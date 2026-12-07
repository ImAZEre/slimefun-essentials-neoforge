package io.github.imazere.slimefunessentials.compat.jade;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.SlimefunClientRegistry;
import io.github.imazere.slimefunessentials.client.SlimefunItemEntry;
import io.github.imazere.slimefunessentials.client.TexturePaths;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Jade hook stub using BoundBlock-annotated listings from the Phase 3 catalog.
 */
public final class JadeIntegrationStub {
    private JadeIntegrationStub() {}

    public static void initIfPresent() {
        if (!CompatUtils.isJadeLoaded()) {
            return;
        }
        long boundBlocks =
                SlimefunClientRegistry.items().stream()
                        .filter(i -> i.displayName().contains("[BoundBlock]"))
                        .count();
        SlimefunEssentials.LOGGER.info(
                "Jade detected — BoundBlock tooltip stub: {} block candidates of {} items",
                boundBlocks,
                SlimefunClientRegistry.itemCount());
        SlimefunClientRegistry.items().stream()
                .filter(i -> i.displayName().contains("[BoundBlock]"))
                .limit(5)
                .forEach(
                        (SlimefunItemEntry item) ->
                                SlimefunEssentials.LOGGER.debug(
                                        "Jade texture probe: {} -> {}",
                                        item.id(),
                                        TexturePaths.blockTexture(item.id())));
    }
}
