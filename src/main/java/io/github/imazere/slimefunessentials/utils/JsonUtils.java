package io.github.imazere.slimefunessentials.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * Small Gson helpers ported from upstream Fabric SlimefunEssentials (no Minecraft types).
 */
public final class JsonUtils {
    private JsonUtils() {}

    public static JsonObject get(JsonObject parent, String key, JsonObject def) {
        return parent.get(key) instanceof JsonObject json ? json : def;
    }

    public static JsonArray get(JsonObject parent, String key, JsonArray def) {
        JsonElement value = parent.get(key);
        if (value instanceof JsonArray array) {
            return array;
        } else if (value == null) {
            return def;
        }
        JsonArray array = new JsonArray();
        array.add(value);
        return array;
    }

    public static String get(JsonObject parent, String key, String def) {
        return parent.get(key) instanceof JsonPrimitive primitive && primitive.isString()
                ? primitive.getAsString()
                : def;
    }

    public static boolean get(JsonObject parent, String key, boolean def) {
        return parent.get(key) instanceof JsonPrimitive primitive && primitive.isBoolean()
                ? primitive.getAsBoolean()
                : def;
    }

    public static Integer get(JsonObject parent, String key, Integer def) {
        return parent.get(key) instanceof JsonPrimitive primitive && primitive.isNumber()
                ? primitive.getAsInt()
                : def;
    }
}
