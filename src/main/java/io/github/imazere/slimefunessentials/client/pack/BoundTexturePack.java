package io.github.imazere.slimefunessentials.client.pack;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddPackFindersEvent;

import io.github.imazere.slimefunessentials.SlimefunEssentials;

/**
 * Registers slimefun-resourcepack v0.1.1 art (staged under {@code resourcepack/} in the mod jar) as a
 * built-in client pack for Bound* block/item IDs — replaces Fabric MBP/CMD texture hacks.
 */
@EventBusSubscriber(modid = SlimefunEssentials.MOD_ID, value = Dist.CLIENT)
public final class BoundTexturePack {
    private BoundTexturePack() {}

    @SubscribeEvent
    public static void addPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.CLIENT_RESOURCES) {
            return;
        }
        event.addPackFinders(
                Identifier.fromNamespaceAndPath(SlimefunEssentials.MOD_ID, "resourcepack"),
                PackType.CLIENT_RESOURCES,
                Component.literal("Slimefun Bound* Textures (v0.1.1)"),
                PackSource.BUILT_IN,
                false,
                Pack.Position.TOP);
        SlimefunEssentials.LOGGER.info("Registered built-in Bound* texture pack from slimefun-resourcepack v0.1.1");
    }
}
