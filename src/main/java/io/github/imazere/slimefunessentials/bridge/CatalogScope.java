package io.github.imazere.slimefunessentials.bridge;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Which namespaces {@link NeoForgeCatalogBridge} imports into the client registry. */
public enum CatalogScope {
    /** Phase 2: {@code slimefun} only. */
    CORE_ONLY,
    /** Phase 3 addons only (Waves + Mechanization). */
    ADDONS_ONLY,
    /** Phase 3 default: CORE + Waves + Mechanization. */
    CORE_AND_ADDONS;

    public boolean accepts(SlimefunItemId id) {
        if (id == null) {
            return false;
        }
        return switch (this) {
            case CORE_ONLY -> NeoForgeCoreBridge.isCoreId(id);
            case ADDONS_ONLY -> AddonNamespaces.isAddon(id);
            case CORE_AND_ADDONS -> AddonNamespaces.isCoreOrAddon(id);
        };
    }
}
