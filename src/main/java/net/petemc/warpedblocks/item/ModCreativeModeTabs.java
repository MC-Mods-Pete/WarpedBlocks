package net.petemc.warpedblocks.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.petemc.warpedblocks.WarpedBlocks;
import net.petemc.warpedblocks.block.ModBlocks;

public class ModCreativeModeTabs {
    public static final ItemGroup WARPED_BLOCK_TAB = Registry.register(Registries.ITEM_GROUP,
            new Identifier(WarpedBlocks.MOD_ID, "warped_blocks_tab"),
            FabricItemGroup.builder().displayName(Text.translatable("creativetab.warpedblocks_tab"))
                    .icon(() -> new ItemStack(ModBlocks.WARPED_NETHERRACK)).entries((displayContext, entries) -> {
                        entries.add(ModBlocks.WARPED_NETHERRACK);
                        entries.add(ModBlocks.WARPED_NETHERRACK_STAIRS);
                        entries.add(ModBlocks.WARPED_NETHERRACK_SLAB);
                        entries.add(ModBlocks.WARPED_NETHERRACK_WALL);
                        entries.add(ModBlocks.WARPED_NETHERRACK_BUTTON);
                        entries.add(ModBlocks.WARPED_NETHERRACK_PLATE);
                        entries.add(ModBlocks.CHISELED_WARPED_NETHERRACK);
                        entries.add(ModBlocks.POLISHED_WARPED_NETHERRACK);
                        entries.add(ModBlocks.POLISHED_WARPED_NETHERRACK_STAIRS);
                        entries.add(ModBlocks.POLISHED_WARPED_NETHERRACK_SLAB);
                        entries.add(ModBlocks.POLISHED_WARPED_NETHERRACK_WALL);
                        entries.add(ModBlocks.POLISHED_WARPED_NETHERRACK_BUTTON);
                        entries.add(ModBlocks.POLISHED_WARPED_NETHERRACK_PLATE);
                        entries.add(ModBlocks.WARPED_NETHERRACK_BRICKS);
                        entries.add(ModBlocks.WARPED_NETHERRACK_BRICK_STAIRS);
                        entries.add(ModBlocks.WARPED_NETHERRACK_BRICK_SLAB);
                        entries.add(ModBlocks.WARPED_NETHERRACK_BRICK_WALL);
                        //entries.add(ModBlocks.WARPED_STONE);
                    }).build());

    public static void registerItemGroups() {
        WarpedBlocks.LOGGER.info("Registering Item Groups for " + WarpedBlocks.MOD_ID);
    }
}
