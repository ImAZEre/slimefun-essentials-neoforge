package io.github.imazere.slimefunessentials.compat.cloth;

import java.util.ArrayList;
import java.util.List;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import io.github.imazere.slimefunessentials.config.ModConfig;
import io.github.imazere.slimefunessentials.utils.CompatUtils;

/** Cloth Config UI mirroring mature Fabric options for Bound* / recipe viewers / addons. */
public final class ConfigScreen {
    private ConfigScreen() {}

    public static Screen build(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("slimefun_essentials.title"));

        ConfigEntryBuilder entries = builder.entryBuilder();
        ConfigCategory general =
                builder.getOrCreateCategory(Component.translatable("slimefun_essentials.config.category.general"));
        ConfigCategory visual =
                builder.getOrCreateCategory(Component.translatable("slimefun_essentials.config.category.visual"));

        general.addEntry(entries.startBooleanToggle(
                        Component.translatable("slimefun_essentials.config.option.block_features"),
                        ModConfig.blockFeatures())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("slimefun_essentials.config.option.block_features.tooltip"))
                .setRequirement(CompatUtils::isBlockFeatureModLoaded)
                .setSaveConsumer(ModConfig::setBlockFeatures)
                .build());

        general.addEntry(entries.startBooleanToggle(
                        Component.translatable("slimefun_essentials.config.option.recipe_features"),
                        ModConfig.recipeFeatures())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("slimefun_essentials.config.option.recipe_features.tooltip"))
                .setRequirement(CompatUtils::isRecipeModLoaded)
                .setSaveConsumer(ModConfig::setRecipeFeatures)
                .build());

        general.addEntry(entries.startStrList(
                        Component.translatable("slimefun_essentials.config.option.addons"),
                        new ArrayList<>(ModConfig.getAddons()))
                .setDefaultValue(new ArrayList<>(List.of("Slimefun", "InfinityExpansion")))
                .setTooltip(Component.translatable("slimefun_essentials.config.option.addons.tooltip"))
                .setSaveConsumer(ModConfig::setAddons)
                .build());

        general.addEntry(entries.startBooleanToggle(
                        Component.translatable("slimefun_essentials.config.option.auto_toggle_addons"),
                        ModConfig.autoToggleAddons())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("slimefun_essentials.config.option.auto_toggle_addons.tooltip"))
                .setSaveConsumer(ModConfig::setAutoToggleAddons)
                .build());

        visual.addEntry(entries.startBooleanToggle(
                        Component.translatable("slimefun_essentials.config.option.replace_item_identifiers"),
                        ModConfig.replaceItemIdentifiers())
                .setDefaultValue(true)
                .setTooltip(Component.translatable(
                        "slimefun_essentials.config.option.replace_item_identifiers.tooltip"))
                .setSaveConsumer(ModConfig::setReplaceItemIdentifiers)
                .build());

        visual.addEntry(entries.startBooleanToggle(
                        Component.translatable("slimefun_essentials.config.option.hide_background_tooltips"),
                        ModConfig.hideBackgroundTooltips())
                .setDefaultValue(true)
                .setTooltip(Component.translatable(
                        "slimefun_essentials.config.option.hide_background_tooltips.tooltip"))
                .setSaveConsumer(ModConfig::setHideBackgroundTooltips)
                .build());

        builder.setSavingRunnable(ModConfig::save);
        return builder.build();
    }
}
