package io.github.imazere.slimefunessentials.compat.emi;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiStack;

public final class SlimefunEmiCategory extends EmiRecipeCategory {
    private final Component displayName;

    public SlimefunEmiCategory(Identifier id, EmiStack workstation) {
        super(id, workstation);
        this.displayName = workstation.getName();
    }

    @Override
    public Component getName() {
        return displayName;
    }
}
