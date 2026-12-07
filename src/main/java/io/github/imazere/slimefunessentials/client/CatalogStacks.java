package io.github.imazere.slimefunessentials.client;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Resolves catalog id strings into {@link ItemStack}s for recipe viewers.
 *
 * <p>Supports namespace:path Bound/vanilla ids, {@code sfId|vanillaId} dual listings,
 * {@code %chance%id} chance prefixes (EMI), {@code @entity}/{@code @baby_*} markers, and tags.
 */
public final class CatalogStacks {
    private CatalogStacks() {}

    public record ParsedId(String raw, String itemId, float chance, boolean entity, boolean baby, boolean tag) {
        public static ParsedId ofItem(String itemId, float chance) {
            return new ParsedId(itemId, itemId, chance, false, false, false);
        }
    }

    public static ParsedId parse(String raw) {
        if (raw == null || raw.isBlank()) {
            return ParsedId.ofItem("minecraft:air", 1.0f);
        }
        String id = raw.trim();
        float chance = 1.0f;

        if (id.indexOf('|') >= 0) {
            String[] parts = id.split("\\|", 2);
            // Prefer the Bound*/SF id (left), fall back to vanilla (right).
            String left = parts[0].trim();
            String right = parts.length > 1 ? parts[1].trim() : left;
            id = left.contains(":") ? left : right;
        }

        if (id.startsWith("%")) {
            int end = id.indexOf('%', 1);
            if (end > 1) {
                try {
                    chance = Float.parseFloat(id.substring(1, end));
                } catch (NumberFormatException ignored) {
                    chance = 1.0f;
                }
                id = id.substring(end + 1);
            }
        }

        boolean baby = false;
        boolean entity = false;
        if (id.startsWith("@baby_")) {
            entity = true;
            baby = true;
            id = id.substring("@baby_".length());
        } else if (id.startsWith("@")) {
            entity = true;
            id = id.substring(1);
        }

        boolean tag = id.startsWith("#");
        if (tag) {
            id = id.substring(1);
        }

        if (!id.contains(":")) {
            String defaultNs = entity ? "minecraft" : "slimefun";
            id = defaultNs + ":" + id.toLowerCase(Locale.ROOT);
        } else {
            id = id.toLowerCase(Locale.ROOT);
        }

        return new ParsedId(raw, id, chance, entity, baby, tag);
    }

    public static ItemStack stack(String rawId) {
        ParsedId parsed = parse(rawId);
        if (parsed.entity()) {
            // Entity ingredients: show a spawn-egg stand-in when available, else barrier.
            Identifier eggId = Identifier.fromNamespaceAndPath("minecraft", parsed.itemId().replace(':', '_') + "_spawn_egg");
            Optional<Item> egg = BuiltInRegistries.ITEM.getOptional(eggId);
            if (egg.isPresent()) {
                return new ItemStack(egg.get());
            }
            Identifier entityItem = Identifier.parse(parsed.itemId().contains(":") ? parsed.itemId() : "minecraft:" + parsed.itemId());
            return BuiltInRegistries.ITEM.getOptional(entityItem).map(ItemStack::new).orElseGet(() -> new ItemStack(Items.BARRIER));
        }

        Identifier id = Identifier.parse(parsed.itemId());
        Optional<Item> item = BuiltInRegistries.ITEM.getOptional(id);
        if (item.isPresent()) {
            return new ItemStack(item.get());
        }

        // Catalog may list a SF id whose BoundItem uses the same registry path.
        Optional<SlimefunItemEntry> entry = findCatalogItem(parsed.itemId());
        if (entry.isPresent()) {
            Identifier vanilla = Identifier.parse(entry.get().vanillaItemId());
            return BuiltInRegistries.ITEM.getOptional(vanilla).map(ItemStack::new).orElse(ItemStack.EMPTY);
        }
        return ItemStack.EMPTY;
    }

    public static List<ItemStack> stacks(Iterable<String> rawIds) {
        List<ItemStack> out = new ArrayList<>();
        for (String raw : rawIds) {
            ItemStack stack = stack(raw);
            if (!stack.isEmpty()) {
                out.add(stack);
            }
        }
        return out;
    }

    public static ItemStack resultStack(SlimefunRecipeEntry recipe) {
        ItemStack direct = stack(recipe.resultId());
        if (!direct.isEmpty()) {
            return direct;
        }
        return findCatalogItem(recipe.resultId())
                .map(e -> stack(e.vanillaItemId()))
                .orElse(ItemStack.EMPTY);
    }

    public static ItemStack categoryIcon(String categoryId) {
        ItemStack direct = stack(categoryId);
        if (!direct.isEmpty()) {
            return direct;
        }
        return findCatalogItem(categoryId)
                .map(e -> {
                    ItemStack sf = stack(e.id());
                    return sf.isEmpty() ? stack(e.vanillaItemId()) : sf;
                })
                .orElse(new ItemStack(Items.CRAFTING_TABLE));
    }

    private static Optional<SlimefunItemEntry> findCatalogItem(String id) {
        Optional<SlimefunItemEntry> exact = SlimefunClientRegistry.findItem(id);
        if (exact.isPresent()) {
            return exact;
        }
        // Try without namespace defaulting quirks
        return SlimefunClientRegistry.items().stream()
                .filter(e -> e.id().equalsIgnoreCase(id) || e.id().endsWith(":" + id))
                .findFirst();
    }
}
