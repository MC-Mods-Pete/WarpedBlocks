package net.petemc.warpedblocks;

import net.fabricmc.api.ModInitializer;
import net.petemc.warpedblocks.block.ModBlocks;
import net.petemc.warpedblocks.item.ModCreativeModeTabs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WarpedBlocks implements ModInitializer {
    public static final String MOD_ID = "warpedblocks";
    public static final String MOD_NAME = "Warped Blocks";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing the {} Mod", MOD_NAME);
        ModBlocks.registerModBlocks();
        ModCreativeModeTabs.registerItemGroups();
    }
}
