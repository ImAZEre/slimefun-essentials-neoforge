package io.github.imazere.slimefunessentials.compat.emi;

import java.util.List;

import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import dev.emi.emi.api.stack.EmiStack;

/**
 * Lightweight entity ingredient for EMI.
 *
 * <p>Full live-entity rendering from Fabric upstream is deferred; we expose a stable stack with
 * chance support and entity identity for recipe matching.
 */
public final class EntityEmiStack extends EmiStack {
    private final EntityType<?> type;
    private final boolean baby;

    public EntityEmiStack(EntityType<?> type, boolean baby) {
        this.type = type;
        this.baby = baby;
    }

    public EntityType<?> entityType() {
        return type;
    }

    public boolean baby() {
        return baby;
    }

    @Override
    public EmiStack copy() {
        EntityEmiStack copy = new EntityEmiStack(type, baby);
        copy.amount = amount;
        copy.chance = chance;
        copy.remainder = remainder;
        copy.comparison = comparison;
        return copy;
    }

    @Override
    public boolean isEmpty() {
        return type == null;
    }

    @Override
    public DataComponentPatch getComponentChanges() {
        return DataComponentPatch.EMPTY;
    }

    @Override
    public Object getKey() {
        return type;
    }

    @Override
    public Identifier getId() {
        return BuiltInRegistries.ENTITY_TYPE.getKey(type);
    }

    @Override
    public ItemStack getItemStack() {
        // Stand-in icon so EMI slots remain visible without EMI internal entity render helpers.
        return new ItemStack(Items.NAME_TAG);
    }

    @Override
    public List<Component> getTooltipText() {
        return List.of(getName());
    }

    @Override
    public Component getName() {
        Component base = type.getDescription();
        if (baby) {
            return Component.literal("Baby ").append(base);
        }
        return base;
    }
}
