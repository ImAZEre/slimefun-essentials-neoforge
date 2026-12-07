package io.github.imazere.slimefunessentials.compat.rei;

import java.util.List;

import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryStacks;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class SlimefunReiCategory implements DisplayCategory<SlimefunReiDisplay> {
    private final CategoryIdentifier<SlimefunReiDisplay> identifier;
    private final Component title;
    private final Renderer icon;

    public SlimefunReiCategory(CategoryIdentifier<SlimefunReiDisplay> identifier, ItemStack iconStack) {
        this.identifier = identifier;
        this.title = Component.literal(identifier.getPath());
        this.icon = EntryStacks.of(iconStack);
    }

    @Override
    public CategoryIdentifier<? extends SlimefunReiDisplay> getCategoryIdentifier() {
        return identifier;
    }

    @Override
    public Component getTitle() {
        return title;
    }

    @Override
    public Renderer getIcon() {
        return icon;
    }

    @Override
    public int getDisplayHeight() {
        return 72;
    }

    @Override
    public int getDisplayWidth(SlimefunReiDisplay display) {
        return 144;
    }

    @Override
    public List<Widget> setupDisplay(SlimefunReiDisplay display, Rectangle bounds) {
        List<Widget> widgets = new java.util.ArrayList<>();
        widgets.add(Widgets.createRecipeBase(bounds));
        Point start = new Point(bounds.x + 4, bounds.y + 4);
        int i = 0;
        for (var input : display.getInputEntries()) {
            widgets.add(Widgets.createSlot(new Point(start.x + (i % 3) * 18, start.y + (i / 3) * 18))
                    .entries(input)
                    .markInput());
            i++;
        }
        if (!display.getOutputEntries().isEmpty()) {
            widgets.add(Widgets.createSlot(new Point(bounds.x + 108, bounds.y + 22))
                    .entries(display.getOutputEntries().getFirst())
                    .markOutput());
        }
        return widgets;
    }
}
