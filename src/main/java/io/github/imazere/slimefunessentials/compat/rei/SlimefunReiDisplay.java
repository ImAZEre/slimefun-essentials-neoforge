package io.github.imazere.slimefunessentials.compat.rei;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mojang.serialization.MapCodec;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.display.DisplaySerializer;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.slimefunessentials.client.CatalogStacks;
import io.github.imazere.slimefunessentials.client.SlimefunRecipeEntry;

public final class SlimefunReiDisplay implements Display {
    private final CategoryIdentifier<SlimefunReiDisplay> category;
    private final List<EntryIngredient> inputs;
    private final List<EntryIngredient> outputs;

    public static final DisplaySerializer<SlimefunReiDisplay> SERIALIZER = DisplaySerializer.of(
            MapCodec.unit(() -> {
                throw new UnsupportedOperationException("Slimefun REI displays are client-only");
            }),
            StreamCodec.of(
                    (RegistryFriendlyByteBuf buf, //
                            SlimefunReiDisplay value) -> {
                        throw new UnsupportedOperationException("Slimefun REI displays are client-only");
                    },
                    (RegistryFriendlyByteBuf buf) -> {
                        throw new UnsupportedOperationException("Slimefun REI displays are client-only");
                    }),
            false);

    public SlimefunReiDisplay(CategoryIdentifier<SlimefunReiDisplay> category, SlimefunRecipeEntry recipe) {
        this.category = category;
        List<EntryIngredient> in = new ArrayList<>();
        for (ItemStack stack : CatalogStacks.stacks(recipe.inputIds())) {
            in.add(EntryIngredients.of(stack));
        }
        this.inputs = List.copyOf(in);
        ItemStack out = CatalogStacks.resultStack(recipe);
        this.outputs = out.isEmpty() ? List.of() : List.of(EntryIngredients.of(out));
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        return inputs;
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return outputs;
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return category;
    }

    @Override
    public Optional<Identifier> getDisplayLocation() {
        return Optional.empty();
    }

    @Override
    public DisplaySerializer<? extends Display> getSerializer() {
        return SERIALIZER;
    }
}
