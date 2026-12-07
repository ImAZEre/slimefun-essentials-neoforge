package dev.emi.emi.api.stack;

import java.util.List;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

/** Compile-time stub for EMI ingredients. */
public interface EmiIngredient {
    List<EmiStack> getEmiStacks();

    long getAmount();

    EmiIngredient setAmount(long amount);

    float getChance();

    EmiIngredient setChance(float chance);

    EmiIngredient copy();

    static EmiIngredient of(TagKey<Item> tag, long amount) {
        return EmiStack.of(net.minecraft.world.item.Items.BARRIER, amount).setChance(1.0f);
    }

    static EmiIngredient of(List<? extends EmiIngredient> ingredients, long amount) {
        if (ingredients == null || ingredients.isEmpty()) {
            return EmiStack.EMPTY;
        }
        return ingredients.getFirst().copy().setAmount(amount);
    }
}
