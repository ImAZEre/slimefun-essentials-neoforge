package io.github.imazere.slimefunessentials.compat.emi;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;

import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;

import io.github.imazere.slimefunessentials.client.CatalogStacks;
import io.github.imazere.slimefunessentials.client.SlimefunRecipeEntry;

/**
 * Maps catalog ingredient/result id strings into EMI stacks, including chance and entity forms
 * when present in the catalog strings.
 */
public final class EmiIdInterpreter {
    public List<EmiIngredient> inputsOf(SlimefunRecipeEntry recipe) {
        List<EmiIngredient> inputs = new ArrayList<>();
        for (String raw : recipe.inputIds()) {
            inputs.add(ingredient(raw));
        }
        return inputs;
    }

    public List<EmiStack> outputsOf(SlimefunRecipeEntry recipe) {
        CatalogStacks.ParsedId parsed = CatalogStacks.parse(recipe.resultId());
        EmiStack stack = stack(parsed);
        return List.of(stack);
    }

    public EmiIngredient ingredient(String raw) {
        CatalogStacks.ParsedId parsed = CatalogStacks.parse(raw);
        if (parsed.entity()) {
            return entityStack(parsed).setChance(parsed.chance());
        }
        return stack(parsed).setChance(parsed.chance());
    }

    public EmiStack stack(CatalogStacks.ParsedId parsed) {
        if (parsed.entity()) {
            return entityStack(parsed).setChance(parsed.chance());
        }
        ItemStack item = CatalogStacks.stack(parsed.raw());
        return EmiStack.of(item).setChance(parsed.chance());
    }

    private EmiStack entityStack(CatalogStacks.ParsedId parsed) {
        Identifier id = Identifier.parse(parsed.itemId().contains(":") ? parsed.itemId() : "minecraft:" + parsed.itemId());
        EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getOptional(id).orElse(null);
        if (type == null) {
            return EmiStack.of(CatalogStacks.stack(parsed.raw())).setChance(parsed.chance());
        }
        return new EntityEmiStack(type, parsed.baby()).setChance(parsed.chance());
    }
}
