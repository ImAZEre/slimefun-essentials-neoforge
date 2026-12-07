package io.github.imazere.slimefunessentials.bridge;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Known slimefun-addons-neoforge namespaces (Waves 1–3 + Mechanization).
 *
 * <p>Addons register into the shared SlimefunApi under their own mod id namespaces; Phase 3
 * discovery allowlists these ids (plus CORE {@code slimefun}).
 */
public final class AddonNamespaces {
    public static final Set<String> WAVE_1 = Set.of(
            "simpleutils",
            "infinityexpansion",
            "exoticgarden",
            "fluffymachines",
            "dynatech");

    public static final Set<String> WAVE_2 = Set.of(
            "galactifun",
            "slimefunwarfare",
            "foxymachines",
            "gastronomicon",
            "supreme");

    public static final Set<String> WAVE_3 = Set.of(
            "compressioncraft",
            "ultimategenerators2",
            "betternucleargenerator",
            "fastmachines",
            "extratools",
            "advancedtech",
            "fnamplifications",
            "electricspawners",
            "soundmuffler",
            "slimefunorechunks",
            "coloredenderchests",
            "geneticchickengineering",
            "transcendence",
            "sfcalc",
            "worldeditslimefun");

    public static final Set<String> MECHANIZATION = Set.of("mechanization");

    private static final Set<String> ALL_ADDONS;

    static {
        LinkedHashSet<String> all = new LinkedHashSet<>();
        all.addAll(WAVE_1);
        all.addAll(WAVE_2);
        all.addAll(WAVE_3);
        all.addAll(MECHANIZATION);
        ALL_ADDONS = Collections.unmodifiableSet(all);
    }

    private AddonNamespaces() {}

    public static Set<String> allAddons() {
        return ALL_ADDONS;
    }

    public static boolean isAddon(String namespace) {
        return namespace != null && ALL_ADDONS.contains(namespace.toLowerCase(Locale.ROOT));
    }

    public static boolean isAddon(SlimefunItemId id) {
        return id != null && isAddon(id.namespace());
    }

    public static boolean isCoreOrAddon(SlimefunItemId id) {
        return NeoForgeCoreBridge.isCoreId(id) || isAddon(id);
    }
}
