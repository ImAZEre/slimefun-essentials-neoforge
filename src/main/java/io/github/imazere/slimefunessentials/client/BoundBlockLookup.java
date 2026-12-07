package io.github.imazere.slimefunessentials.client;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import io.github.imazere.slimefun.Slimefun;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBinding;
import io.github.imazere.slimefun.bridge.machine.MachineBlock;
import io.github.imazere.slimefun.bridge.machine.MachineBlockEntity;

import io.github.imazere.slimefunessentials.utils.CompatUtils;

/**
 * Resolves placed BoundBlock / BoundMachine blocks without Bukkit SSE/MBP.
 *
 * <p>Registry key == {@link SlimefunItemId}; machines also expose {@link MachineBlock#slimefunId()}.
 */
public final class BoundBlockLookup {
    private BoundBlockLookup() {}

    public static Optional<SlimefunItemId> slimefunIdAt(BlockGetter level, BlockPos pos) {
        if (level == null || pos == null || !CompatUtils.isSlimefunNeoForgeLoaded() || !Slimefun.isLoaded()) {
            return Optional.empty();
        }
        BlockState state = level.getBlockState(pos);
        return slimefunId(state, level.getBlockEntity(pos));
    }

    public static Optional<SlimefunItemId> slimefunId(BlockState state, BlockEntity blockEntity) {
        if (state == null || !CompatUtils.isSlimefunNeoForgeLoaded() || !Slimefun.isLoaded()) {
            return Optional.empty();
        }
        Block block = state.getBlock();
        if (block instanceof MachineBlock machine) {
            return Optional.of(machine.slimefunId());
        }
        if (blockEntity instanceof MachineBlockEntity machineBe) {
            return Optional.of(machineBe.slimefunId());
        }
        Identifier key = BuiltInRegistries.BLOCK.getKey(block);
        if (key == null || Identifier.DEFAULT_NAMESPACE.equals(key.getNamespace()) && "air".equals(key.getPath())) {
            return Optional.empty();
        }
        SlimefunItemId candidate = new SlimefunItemId(key.getNamespace(), key.getPath());
        if (Slimefun.getInstance().itemBridge().isBound(candidate)) {
            return Optional.of(candidate);
        }
        return Optional.empty();
    }

    public static Optional<String> displayName(SlimefunItemId id) {
        if (id == null || !CompatUtils.isSlimefunNeoForgeLoaded() || !Slimefun.isLoaded()) {
            return Optional.empty();
        }
        return Slimefun.api().items().get(id).map(SlimefunItem::getDisplayName);
    }

    public static ItemStack itemStack(SlimefunItemId id) {
        if (id == null || !CompatUtils.isSlimefunNeoForgeLoaded() || !Slimefun.isLoaded()) {
            return ItemStack.EMPTY;
        }
        Optional<MinecraftItemBinding> binding = Slimefun.getInstance().itemBridge().get(id);
        if (binding.isPresent()) {
            return new ItemStack(binding.get().item().get());
        }
        Identifier key = Identifier.fromNamespaceAndPath(id.namespace(), id.path());
        return BuiltInRegistries.ITEM.getOptional(key).map(ItemStack::new).orElse(ItemStack.EMPTY);
    }

    public static boolean isBoundBlock(SlimefunItemId id) {
        if (id == null || !CompatUtils.isSlimefunNeoForgeLoaded() || !Slimefun.isLoaded()) {
            return false;
        }
        return Slimefun.getInstance()
                .itemBridge()
                .get(id)
                .map(MinecraftItemBinding::hasBlock)
                .orElse(false);
    }
}
