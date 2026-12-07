package dev.emi.emi.api.stack;

import java.util.Collections;
import java.util.List;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;

import dev.emi.emi.api.render.EmiRenderable;

/**
 * Compile-time stub for EMI item/fluid stacks.
 *
 * <p>Runtime EMI replaces this class when the mod is installed. Method shapes match EMI 1.1.x.
 */
public abstract class EmiStack implements EmiIngredient, EmiRenderable {
    public static final EmiStack EMPTY = new ItemEmiStack(ItemStack.EMPTY, 0);

    protected long amount = 1;
    protected float chance = 1.0f;
    protected EmiStack remainder = null;
    protected Comparison comparison = Comparison.compareData(EmiStack::getKey);

    public static EmiStack of(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return EMPTY;
        }
        return of(stack, stack.getCount());
    }

    public static EmiStack of(ItemStack stack, long amount) {
        if (stack == null || stack.isEmpty() || amount <= 0) {
            return EMPTY;
        }
        return new ItemEmiStack(stack.copy(), amount);
    }

    public static EmiStack of(ItemLike item) {
        return of(new ItemStack(item));
    }

    public static EmiStack of(ItemLike item, long amount) {
        return of(new ItemStack(item), amount);
    }

    public static EmiStack of(ItemLike item, DataComponentPatch patch) {
        ItemStack stack = new ItemStack(item);
        if (patch != null) {
            stack.applyComponents(patch);
        }
        return of(stack);
    }

    public static EmiStack of(ItemLike item, DataComponentPatch patch, long amount) {
        ItemStack stack = new ItemStack(item);
        if (patch != null) {
            stack.applyComponents(patch);
        }
        return of(stack, amount);
    }

    public static EmiStack of(Fluid fluid) {
        return EMPTY;
    }

    public static EmiStack of(Fluid fluid, long amount) {
        return EMPTY;
    }

    public static EmiStack of(Fluid fluid, DataComponentPatch patch) {
        return EMPTY;
    }

    public static EmiStack of(Fluid fluid, DataComponentPatch patch, long amount) {
        return EMPTY;
    }

    @Override
    public List<EmiStack> getEmiStacks() {
        return Collections.singletonList(this);
    }

    public EmiStack getRemainder() {
        return remainder == null ? EMPTY : remainder;
    }

    public EmiStack setRemainder(EmiStack remainder) {
        this.remainder = remainder;
        return this;
    }

    public EmiStack comparison(Comparison comparison) {
        this.comparison = comparison == null ? Comparison.compareData(EmiStack::getKey) : comparison;
        return this;
    }

    public abstract EmiStack copy();

    public abstract boolean isEmpty();

    @Override
    public long getAmount() {
        return amount;
    }

    @Override
    public EmiStack setAmount(long amount) {
        this.amount = amount;
        return this;
    }

    @Override
    public float getChance() {
        return chance;
    }

    @Override
    public EmiStack setChance(float chance) {
        this.chance = chance;
        return this;
    }

    public abstract DataComponentPatch getComponentChanges();

    public <T> T get(DataComponentType<? extends T> type) {
        return null;
    }

    public abstract Object getKey();

    public abstract Identifier getId();

    public ItemStack getItemStack() {
        return ItemStack.EMPTY;
    }

    public boolean isEqual(EmiStack other) {
        return other != null && comparison.compare(this, other);
    }

    public abstract List<Component> getTooltipText();

    public abstract Component getName();

    @Override
    public void render(GuiGraphicsExtractor draw, int x, int y, float delta) {
        ItemStack stack = getItemStack();
        if (!stack.isEmpty()) {
            draw.item(stack, x, y);
        }
    }

    private static final class ItemEmiStack extends EmiStack {
        private final ItemStack stack;

        private ItemEmiStack(ItemStack stack, long amount) {
            this.stack = stack == null ? ItemStack.EMPTY : stack;
            this.amount = amount;
        }

        @Override
        public EmiStack copy() {
            ItemEmiStack copy = new ItemEmiStack(stack.copy(), amount);
            copy.chance = chance;
            copy.remainder = remainder;
            copy.comparison = comparison;
            return copy;
        }

        @Override
        public boolean isEmpty() {
            return stack.isEmpty() || amount <= 0;
        }

        @Override
        public DataComponentPatch getComponentChanges() {
            return stack.getComponentsPatch();
        }

        @Override
        public Object getKey() {
            return stack.getItem();
        }

        @Override
        public Identifier getId() {
            return BuiltInRegistries.ITEM.getKey(stack.getItem());
        }

        @Override
        public ItemStack getItemStack() {
            if (stack.isEmpty()) {
                return ItemStack.EMPTY;
            }
            ItemStack copy = stack.copy();
            copy.setCount((int) Math.min(Integer.MAX_VALUE, Math.max(1, amount)));
            return copy;
        }

        @Override
        public List<Component> getTooltipText() {
            return List.of(getName());
        }

        @Override
        public Component getName() {
            return stack.getHoverName();
        }
    }
}
