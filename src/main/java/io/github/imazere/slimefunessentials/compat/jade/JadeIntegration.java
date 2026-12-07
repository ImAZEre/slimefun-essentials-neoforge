package io.github.imazere.slimefunessentials.compat.jade;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;

import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;
import snownee.jade.api.config.IPluginConfig;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;

import io.github.imazere.slimefunessentials.SlimefunEssentials;
import io.github.imazere.slimefunessentials.client.BoundBlockLookup;
import io.github.imazere.slimefunessentials.config.ModConfig;

/**
 * Jade tooltips for placed Bound* blocks — resolves via NeoForge registry / MachineBlock,
 * not Bukkit SSE placed-block maps or MBP.
 */
@WailaPlugin
public final class JadeIntegration implements IWailaPlugin {
    public static final Identifier BLOCK_INFO =
            Identifier.fromNamespaceAndPath(SlimefunEssentials.MOD_ID, "bound_block");

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        if (!ModConfig.blockFeatures()) {
            SlimefunEssentials.LOGGER.info("Jade plugin skipped (block_features=false)");
            return;
        }

        registration.addRayTraceCallback((hit, accessor, original) -> {
            if (!(accessor instanceof BlockAccessor blockAccessor)) {
                return accessor;
            }
            if (!(hit instanceof BlockHitResult)) {
                return accessor;
            }
            return BoundBlockLookup.slimefunId(blockAccessor.getBlockState(), blockAccessor.getBlockEntity())
                    .map(id -> {
                        ItemStack stack = BoundBlockLookup.itemStack(id);
                        if (stack.isEmpty()) {
                            return accessor;
                        }
                        return registration.blockAccessor()
                                .from(blockAccessor)
                                .serversideRep(stack)
                                .build();
                    })
                    .orElse(accessor);
        });

        registration.registerBlockComponent(BoundBlockComponent.INSTANCE, MachineBlock.class);
        registration.registerBlockComponent(BoundBlockComponent.INSTANCE, net.minecraft.world.level.block.Block.class);

        SlimefunEssentials.LOGGER.info("Jade Bound* tooltip plugin registered");
    }

    private enum BoundBlockComponent implements IBlockComponentProvider {
        INSTANCE;

        @Override
        public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
            if (!ModConfig.blockFeatures()) {
                return;
            }
            BoundBlockLookup.slimefunId(accessor.getBlockState(), accessor.getBlockEntity())
                    .ifPresent((SlimefunItemId id) -> {
                        String name = BoundBlockLookup.displayName(id).orElse(id.path());
                        tooltip.add(Component.literal(name));
                        if (ModConfig.replaceItemIdentifiers()) {
                            tooltip.add(Component.literal(id.toString()));
                        }
                    });
        }

        @Override
        public Identifier getUid() {
            return BLOCK_INFO;
        }
    }
}
