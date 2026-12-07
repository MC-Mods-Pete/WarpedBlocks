package net.petemc.warpedblocks;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.petemc.warpedblocks.block.ModBlocks;
import net.petemc.warpedblocks.item.ModCreativeModeTabs;
import net.petemc.warpedblocks.item.ModItems;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(WarpedBlocks.MOD_ID)
public class WarpedBlocks {
    public static final String MOD_ID = "warpedblocks";
    private static final Logger LOGGER = LogUtils.getLogger();

    public WarpedBlocks(IEventBus modEventBus, ModContainer modContainer) {
        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
    }
}
