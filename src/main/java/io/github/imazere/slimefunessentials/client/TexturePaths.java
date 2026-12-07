package io.github.imazere.slimefunessentials.client;

import java.util.Locale;
import java.util.Objects;

/**
 * Expected slimefun-resourcepack texture / model probe paths for Bound* ids.
 *
 * <p>The published pack (v0.1.1) uses category folders for PNGs (e.g. {@code textures/energy/...})
 * and NeoForge item/blockstate JSON under {@code items/} + {@code blockstates/}. Legacy
 * {@code textures/item|block/} probes remain as fallbacks.
 */
public final class TexturePaths {
    private TexturePaths() {}

    public static String itemModel(String slimefunId) {
        Parts parts = parts(slimefunId);
        return parts.namespace + ":items/" + parts.path + ".json";
    }

    public static String blockstate(String slimefunId) {
        Parts parts = parts(slimefunId);
        return parts.namespace + ":blockstates/" + parts.path + ".json";
    }

    public static String blockModel(String slimefunId) {
        Parts parts = parts(slimefunId);
        return parts.namespace + ":models/block/" + parts.path + ".json";
    }

    /**
     * {@code <namespace>:textures/item/<path>.png} legacy probe.
     */
    public static String itemTexture(String slimefunId) {
        Parts parts = parts(slimefunId);
        return parts.namespace + ":textures/item/" + parts.path + ".png";
    }

    public static String blockTexture(String slimefunId) {
        Parts parts = parts(slimefunId);
        return parts.namespace + ":textures/block/" + parts.path + ".png";
    }

    private static Parts parts(String slimefunId) {
        Objects.requireNonNull(slimefunId, "slimefunId");
        String trimmed = slimefunId.trim().toLowerCase(Locale.ROOT);
        int colon = trimmed.indexOf(':');
        String namespace = colon < 0 ? "slimefun" : trimmed.substring(0, colon);
        String path = colon < 0 ? trimmed : trimmed.substring(colon + 1);
        path = path.replace('.', '/');
        return new Parts(namespace, path);
    }

    private record Parts(String namespace, String path) {}
}
