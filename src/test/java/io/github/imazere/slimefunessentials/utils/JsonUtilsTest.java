package io.github.imazere.slimefunessentials.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;

class JsonUtilsTest {
    @Test
    void readsBooleansAndStringsWithDefaults() {
        JsonObject root = new JsonObject();
        root.addProperty("recipe_features", false);
        root.addProperty("name", "demo");
        assertEquals(false, JsonUtils.get(root, "recipe_features", true));
        assertEquals(true, JsonUtils.get(root, "missing", true));
        assertEquals("demo", JsonUtils.get(root, "name", "x"));
        assertTrue(JsonUtils.get(root, "block_features", true));
    }
}
