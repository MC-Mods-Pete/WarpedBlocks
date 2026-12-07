package net.petemc.warpedblocks.item;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.petemc.warpedblocks.WarpedBlocks;
import net.petemc.warpedblocks.block.ModBlocks;

public class ModCreativeModeTabs {
    public static final CreativeModeTab WARPED_BLOCKS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(WarpedBlocks.MOD_ID, "warped_blocks_tab"),
            FabricCreativeModeTab.builder().title(Component.translatable("creativetab.warpedblocks_tab"))
                    .icon(() -> new ItemStack(ModBlocks.WARPED_NETHERRACK)).displayItems((parameters, output) -> {
                        output.accept(ModBlocks.WARPED_NETHERRACK);
                        output.accept(ModBlocks.WARPED_NETHERRACK_STAIRS);
                        output.accept(ModBlocks.WARPED_NETHERRACK_SLAB);
                        output.accept(ModBlocks.WARPED_NETHERRACK_WALL);
                        output.accept(ModBlocks.WARPED_NETHERRACK_BUTTON);
                        output.accept(ModBlocks.WARPED_NETHERRACK_PLATE);
                        output.accept(ModBlocks.CHISELED_WARPED_NETHERRACK);
                        output.accept(ModBlocks.POLISHED_WARPED_NETHERRACK);
                        output.accept(ModBlocks.POLISHED_WARPED_NETHERRACK_STAIRS);
                        output.accept(ModBlocks.POLISHED_WARPED_NETHERRACK_SLAB);
                        output.accept(ModBlocks.POLISHED_WARPED_NETHERRACK_WALL);
                        output.accept(ModBlocks.POLISHED_WARPED_NETHERRACK_BUTTON);
                        output.accept(ModBlocks.POLISHED_WARPED_NETHERRACK_PLATE);
                        output.accept(ModBlocks.WARPED_NETHERRACK_BRICKS);
                        output.accept(ModBlocks.WARPED_NETHERRACK_BRICK_STAIRS);
                        output.accept(ModBlocks.WARPED_NETHERRACK_BRICK_SLAB);
                        output.accept(ModBlocks.WARPED_NETHERRACK_BRICK_WALL);
                    }).build());

    public static void registerItemGroups() {
        WarpedBlocks.LOGGER.info("Registering Item Groups for " + WarpedBlocks.MOD_ID);
    }
}
