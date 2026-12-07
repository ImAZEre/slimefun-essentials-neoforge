package io.github.imazere.slimefunessentials.config;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.neoforged.fml.loading.FMLPaths;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.utils.JsonUtils;

/**
 * Client config (JSON), ported from Fabric Cloth/Gson config keys.
 *
 * <p>Cloth Config UI is stubbed in Phase 1; values are still loadable/savable from disk.
 */
public final class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static boolean blockFeatures = true;
    private static boolean recipeFeatures = true;
    private static boolean replaceItemIdentifiers = true;
    private static boolean hideBackgroundTooltips = true;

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

    public static Path configPath() {
        return FMLPaths.CONFIGDIR.get().resolve("slimefun_essentials.json");
    }
}
