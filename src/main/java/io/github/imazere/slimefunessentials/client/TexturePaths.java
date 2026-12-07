package io.github.imazere.slimefunessentials.client;

import java.util.Locale;
import java.util.Objects;

/**
 * Expected client resource-pack texture paths for Slimefun / addon item ids.
 *
 * <p>Does not vendor art (pack policy: placeholders / client-side remakes). Provides discovery
 * paths EMI/Jade/resource loaders can probe.
 */
public final class TexturePaths {
    private TexturePaths() {}

    /**
     * {@code <namespace>:textures/item/<path>.png} style location string.
     */
    public static String itemTexture(String slimefunId) {
        Objects.requireNonNull(slimefunId, "slimefunId");
        String trimmed = slimefunId.trim().toLowerCase(Locale.ROOT);
        int colon = trimmed.indexOf(':');
        String namespace = colon < 0 ? "slimefun" : trimmed.substring(0, colon);
        String path = colon < 0 ? trimmed : trimmed.substring(colon + 1);
        path = path.replace('.', '/');
        return namespace + ":textures/item/" + path + ".png";
    }

    public static String blockTexture(String slimefunId) {
        Objects.requireNonNull(slimefunId, "slimefunId");
        String trimmed = slimefunId.trim().toLowerCase(Locale.ROOT);
        int colon = trimmed.indexOf(':');
        String namespace = colon < 0 ? "slimefun" : trimmed.substring(0, colon);
        String path = colon < 0 ? trimmed : trimmed.substring(colon + 1);
        path = path.replace('.', '/');
        return namespace + ":textures/block/" + path + ".png";
    }
}
