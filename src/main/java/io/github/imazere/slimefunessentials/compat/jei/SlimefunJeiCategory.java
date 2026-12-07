package io.github.imazere.slimefunessentials.compat.jei;

import java.util.List;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.CatalogStacks;
import io.github.imazere.slimefunessentials.client.SlimefunRecipeEntry;

public final class SlimefunJeiCategory implements IRecipeCategory<SlimefunRecipeEntry> {
    private final IRecipeType<SlimefunRecipeEntry> type;
    private final Component title;
    private final IDrawable icon;

    public SlimefunJeiCategory(IGuiHelper guiHelper, String categoryId, ItemStack iconStack) {
        String path = categoryId.toLowerCase().replace(':', '_');
        this.type = IRecipeType.create(SlimefunEssentials.MOD_ID, path, SlimefunRecipeEntry.class);
        this.title = Component.literal(categoryId);
        this.icon = guiHelper.createDrawableItemStack(iconStack);
    }

    @Override
    public IRecipeType<SlimefunRecipeEntry> getRecipeType() {
        return type;
    }

    @Override
    public Component getTitle() {
        return title;
    }

    @Override
    public int getWidth() {
        return 144;
    }

    @Override
    public int getHeight() {
        return 72;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, SlimefunRecipeEntry recipe, IFocusGroup focuses) {
        List<ItemStack> inputs = CatalogStacks.stacks(recipe.inputIds());
        for (int i = 0; i < inputs.size(); i++) {
            builder.addSlot(RecipeIngredientRole.INPUT, 1 + (i % 3) * 18, 1 + (i / 3) * 18)
                    .add(inputs.get(i));
        }
        ItemStack output = CatalogStacks.resultStack(recipe);
        if (!output.isEmpty()) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, 108, 19).add(output);
        }
    }

    public Identifier uid() {
        return type.getUid();
    }
}
