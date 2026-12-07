package io.github.imazere.slimefunessentials;

import java.util.Locale;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import io.github.imazere.slimefunessentials.compat.CompatHooks;
import io.github.imazere.slimefunessentials.config.ModConfig;

/**
 * NeoForge entry for Slimefun Essentials (client companion).
 *
 * <p>Port of <a href="https://github.com/JustAHuman-xD/SlimefunEssentials">JustAHuman-xD/SlimefunEssentials</a>
 * (Fabric, MIT) targeting Minecraft 26.3 / NeoForge for
 * <a href="https://github.com/ImAZEre/slimefun4-neoforge">ImAZEre/slimefun4-neoforge</a>.
 *
 * <p><b>Phase 1:</b> skeleton + config + item/recipe listing stubs + optional companion stubs.
 * The original Fabric mod depended on <em>Slimefun Server Essentials</em> plugin packets and
 * Bukkit/CMD item IDs — Phase 2 rewires that to slimefun4-neoforge BoundItem / BoundBlock /
 * RecipeRegistry APIs.
 */
@Mod(SlimefunEssentials.MOD_ID)
public class SlimefunEssentials {
    public static final String MOD_ID = "slimefun_essentials";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static EssentialsHolder INSTANCE;

    public SlimefunEssentials(IEventBus modEventBus, ModContainer modContainer) {
        INSTANCE = new EssentialsHolder(modContainer);
        ModConfig.load();

        LOGGER.info(
                "Slimefun Essentials NeoForge {} loaded (phase=1 skeleton; SSE bridge stubbed; companion stubs={})",
                modContainer.getModInfo().getVersion(),
                CompatHooks.describePresent());
    }

    public static EssentialsHolder getInstance() {
        if (INSTANCE == null) {
            throw new IllegalStateException("Slimefun Essentials is not loaded yet");
        }
        return INSTANCE;
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path.toLowerCase(Locale.ROOT));
    }

    /** Thin holder so unit tests can reason about load without a full game. */
    public record EssentialsHolder(ModContainer container) {}
}
