package io.github.imazere.slimefunessentials.config;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLPaths;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.bridge.AddonNamespaces;
import io.github.imazere.slimefunessentials.utils.JsonUtils;

/**
 * Client config (JSON), ported from Fabric Cloth/Gson config keys.
 *
 * <p>Includes mature Fabric keys: {@code recipe_features}, {@code block_features}, {@code addons},
 * {@code auto_toggle_addons}.
 */
public final class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final List<String> DEFAULT_ADDONS = List.of("Slimefun", "InfinityExpansion");

    private static boolean blockFeatures = true;
    private static boolean recipeFeatures = true;
    private static boolean replaceItemIdentifiers = true;
    private static boolean hideBackgroundTooltips = true;
    private static boolean autoToggleAddons = true;
    private static List<String> addons = new ArrayList<>(DEFAULT_ADDONS);

    private ModConfig() {}

    public static void load() {
        JsonObject root = new JsonObject();
        Path path = configPath();
        if (Files.isRegularFile(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
                var parsed = JsonParser.parseReader(reader);
                if (parsed instanceof JsonObject object) {
                    root = object;
                }
            } catch (Exception e) {
                SlimefunEssentials.LOGGER.error("Failed to read config", e);
            }
        }

        try {
            blockFeatures = JsonUtils.get(root, "block_features", true);
            recipeFeatures = JsonUtils.get(root, "recipe_features", true);
            replaceItemIdentifiers = JsonUtils.get(root, "replace_item_identifiers", true);
            hideBackgroundTooltips = JsonUtils.get(root, "hide_background_tooltips", true);
            autoToggleAddons = JsonUtils.get(root, "auto_toggle_addons", true);

            addons = new ArrayList<>();
            JsonArray defaultArray = new JsonArray();
            for (String addon : DEFAULT_ADDONS) {
                defaultArray.add(addon);
            }
            for (JsonElement element : JsonUtils.get(root, "addons", defaultArray)) {
                if (element instanceof JsonPrimitive primitive && primitive.isString()) {
                    addons.add(primitive.getAsString());
                }
            }
            if (addons.isEmpty()) {
                addons.addAll(DEFAULT_ADDONS);
            }

            if (autoToggleAddons) {
                applyAutoToggleAddons();
            }
        } catch (Exception e) {
            SlimefunEssentials.LOGGER.error("Failed to apply config options", e);
        }
    }

    public static void save() {
        JsonObject root = new JsonObject();
        root.addProperty("block_features", blockFeatures);
        root.addProperty("recipe_features", recipeFeatures);
        root.addProperty("replace_item_identifiers", replaceItemIdentifiers);
        root.addProperty("hide_background_tooltips", hideBackgroundTooltips);
        root.addProperty("auto_toggle_addons", autoToggleAddons);

        JsonArray addonArray = new JsonArray();
        for (String addon : addons) {
            addonArray.add(addon);
        }
        root.add("addons", addonArray);

        Path path = configPath();
        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path)) {
                GSON.toJson(root, writer);
            }
        } catch (IOException e) {
            SlimefunEssentials.LOGGER.error("Failed to save config", e);
        }
    }

    /**
     * When enabled, ensure CORE ({@code Slimefun}) plus every loaded Wave/Mechanization addon mod id
     * appears in the addons list (NeoForge replacement for SSE auto-toggle).
     */
    public static void applyAutoToggleAddons() {
        LinkedHashSet<String> next = new LinkedHashSet<>(addons);
        next.add("Slimefun");
        for (String namespace : AddonNamespaces.allAddons()) {
            if (ModList.get().isLoaded(namespace)) {
                next.add(toConfigAddonName(namespace));
            }
        }
        addons = new ArrayList<>(next);
    }

    public static boolean isAddonEnabled(String namespace) {
        if (namespace == null) {
            return false;
        }
        String ns = namespace.toLowerCase(Locale.ROOT);
        if ("slimefun".equals(ns)) {
            return addons.stream().anyMatch(a -> "slimefun".equalsIgnoreCase(a));
        }
        String expected = toConfigAddonName(ns);
        for (String addon : addons) {
            if (addon.equalsIgnoreCase(expected) || addon.equalsIgnoreCase(ns)) {
                return true;
            }
            if (addon.toLowerCase(Locale.ROOT).replace("_", "").equals(ns.replace("_", ""))) {
                return true;
            }
        }
        return false;
    }

    public static Set<String> enabledNamespaces() {
        LinkedHashSet<String> namespaces = new LinkedHashSet<>();
        for (String addon : addons) {
            namespaces.add(toNamespace(addon));
        }
        return namespaces;
    }

    public static String toNamespace(String configAddonName) {
        if (configAddonName == null || configAddonName.isBlank()) {
            return "slimefun";
        }
        if ("slimefun".equalsIgnoreCase(configAddonName)) {
            return "slimefun";
        }
        // InfinityExpansion -> infinityexpansion
        return configAddonName.trim().toLowerCase(Locale.ROOT);
    }

    public static String toConfigAddonName(String namespace) {
        if (namespace == null || namespace.isBlank() || "slimefun".equalsIgnoreCase(namespace)) {
            return "Slimefun";
        }
        String[] parts = namespace.toLowerCase(Locale.ROOT).split("_");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }
            sb.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        // Keep well-known upstream names matching Fabric defaults.
        String joined = sb.toString();
        if ("Infinityexpansion".equals(joined)) {
            return "InfinityExpansion";
        }
        if ("Exoticgarden".equals(joined)) {
            return "ExoticGarden";
        }
        return joined;
    }

    public static boolean blockFeatures() {
        return blockFeatures;
    }

    public static boolean recipeFeatures() {
        return recipeFeatures;
    }

    public static boolean replaceItemIdentifiers() {
        return replaceItemIdentifiers;
    }

    public static boolean hideBackgroundTooltips() {
        return hideBackgroundTooltips;
    }

    public static boolean autoToggleAddons() {
        return autoToggleAddons;
    }

    public static List<String> getAddons() {
        return List.copyOf(addons);
    }

    public static void setBlockFeatures(boolean value) {
        blockFeatures = value;
    }

    public static void setRecipeFeatures(boolean value) {
        recipeFeatures = value;
    }

    public static void setReplaceItemIdentifiers(boolean value) {
        replaceItemIdentifiers = value;
    }

    public static void setHideBackgroundTooltips(boolean value) {
        hideBackgroundTooltips = value;
    }

    public static void setAutoToggleAddons(boolean value) {
        autoToggleAddons = value;
    }

    public static void setAddons(List<String> value) {
        addons = value == null ? new ArrayList<>(DEFAULT_ADDONS) : new ArrayList<>(value);
    }

    public static Path configPath() {
        return FMLPaths.CONFIGDIR.get().resolve("slimefun_essentials.json");
    }
}
