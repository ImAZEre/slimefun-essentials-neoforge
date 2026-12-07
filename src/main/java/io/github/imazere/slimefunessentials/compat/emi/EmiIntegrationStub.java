package io.github.imazere.slimefunessentials.compat.emi;

import java.util.LinkedHashMap;
import java.util.Map;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.SlimefunClientRegistry;
import io.github.imazere.slimefunessentials.client.SlimefunRecipeEntry;
import io.github.imazere.slimefunessentials.client.TexturePaths;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * EMI hook stub wired to the Phase 3 client catalog.
 *
 * <p>Does not compile against the EMI API yet; logs per-namespace recipe counts and texture
 * discovery paths so a later EMI plugin can register categories.
 */
public final class EmiIntegrationStub {
    private EmiIntegrationStub() {}

    public static void initIfPresent() {
        if (!CompatUtils.isEmiLoaded()) {
            return;
        }
        Map<String, Integer> byNamespace = new LinkedHashMap<>();
        for (SlimefunRecipeEntry recipe : SlimefunClientRegistry.recipes()) {
            String id = recipe.resultId();
            String ns = id.contains(":") ? id.substring(0, id.indexOf(':')) : "slimefun";
            byNamespace.merge(ns, 1, Integer::sum);
        }
        SlimefunEssentials.LOGGER.info(
                "EMI detected — catalog recipe stub: {} recipes across {} namespaces {}",
                SlimefunClientRegistry.recipeCount(),
                byNamespace.size(),
                byNamespace);
        SlimefunClientRegistry.items().stream()
                .limit(5)
                .forEach(
                        item ->
                                SlimefunEssentials.LOGGER.debug(
                                        "EMI texture probe: {} -> {}",
                                        item.id(),
                                        TexturePaths.itemTexture(item.id())));
    }
}
