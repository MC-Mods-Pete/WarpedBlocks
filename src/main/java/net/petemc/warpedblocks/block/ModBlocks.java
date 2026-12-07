package net.petemc.warpedblocks.block;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.petemc.warpedblocks.WarpedBlocks;

public class ModBlocks {
    public static final Block WARPED_NETHERRACK = registerBlock("warped_netherrack",
            new Block(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_STAIRS = registerBlock("warped_netherrack_stairs",
            new StairsBlock(WARPED_NETHERRACK.getDefaultState(), netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_SLAB = registerBlock("warped_netherrack_slab",
            new SlabBlock(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_WALL = registerBlock("warped_netherrack_wall",
            new WallBlock(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_BUTTON = registerBlock("warped_netherrack_button",
            new ButtonBlock(netherrackSettings(Blocks.STONE_BUTTON), BlockSetType.STONE, 10, true));
    public static final Block WARPED_NETHERRACK_PLATE = registerBlock("warped_netherrack_pressure_plate",
            new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING, netherrackSettings(Blocks.TUFF),
                    BlockSetType.STONE));
    public static final Block CHISELED_WARPED_NETHERRACK = registerBlock("chiseled_warped_netherrack",
            new PillarBlock(netherrackSettings(Blocks.TUFF)));


    public static final Block POLISHED_WARPED_NETHERRACK = registerBlock("polished_warped_netherrack",
            new Block(netherrackSettings(Blocks.TUFF)));
    public static final Block POLISHED_WARPED_NETHERRACK_STAIRS = registerBlock("polished_warped_netherrack_stairs",
            new StairsBlock(POLISHED_WARPED_NETHERRACK.getDefaultState(), netherrackSettings(Blocks.TUFF)));
    public static final Block POLISHED_WARPED_NETHERRACK_SLAB = registerBlock("polished_warped_netherrack_slab",
            new SlabBlock(netherrackSettings(Blocks.TUFF)));
    public static final Block POLISHED_WARPED_NETHERRACK_WALL = registerBlock("polished_warped_netherrack_wall",
            new WallBlock(netherrackSettings(Blocks.TUFF)));
    public static final Block POLISHED_WARPED_NETHERRACK_BUTTON = registerBlock("polished_warped_netherrack_button",
            new ButtonBlock(netherrackSettings(Blocks.STONE_BUTTON), BlockSetType.STONE, 10, true));
    public static final Block POLISHED_WARPED_NETHERRACK_PLATE = registerBlock("polished_warped_netherrack_pressure_plate",
            new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING, netherrackSettings(Blocks.TUFF),
                    BlockSetType.STONE));


    public static final Block WARPED_NETHERRACK_BRICKS = registerBlock("warped_netherrack_bricks",
            new Block(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_BRICK_STAIRS = registerBlock("warped_netherrack_brick_stairs",
            new StairsBlock(WARPED_NETHERRACK_BRICKS.getDefaultState(), netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_BRICK_SLAB = registerBlock("warped_netherrack_brick_slab",
            new SlabBlock(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_BRICK_WALL = registerBlock("warped_netherrack_brick_wall",
            new WallBlock(netherrackSettings(Blocks.TUFF)));


    public static final Block WARPED_STONE = registerBlock("warped_stone",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE).sounds(BlockSoundGroup.STONE)));


    private static FabricBlockSettings netherrackSettings(Block copyFrom) {
        return FabricBlockSettings.copyOf(copyFrom).sounds(BlockSoundGroup.NETHERRACK);
    }

    private static Block registerBlock(String name, Block block) {
        Registry.register(Registries.ITEM, new Identifier(WarpedBlocks.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
        return Registry.register(Registries.BLOCK, new Identifier(WarpedBlocks.MOD_ID, name), block);
    }

    public static void registerModBlocks() {
        WarpedBlocks.LOGGER.info("Registering ModBlocks for " + WarpedBlocks.MOD_ID);
    }
}
