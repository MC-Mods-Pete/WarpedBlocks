package net.petemc.warpedblocks.block;

import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.petemc.warpedblocks.WarpedBlocks;

public class ModBlocks {
    // Since 1.21, BlockSetType.STONE pressure plates only react to mobs; this set keeps "everything".
    private static final BlockSetType WARPED_NETHERRACK_SET = new BlockSetType("warped_netherrack", true, true, false,
            BlockSetType.ActivationRule.EVERYTHING, BlockSoundGroup.NETHERRACK,
            SoundEvents.BLOCK_IRON_DOOR_CLOSE, SoundEvents.BLOCK_IRON_DOOR_OPEN, SoundEvents.BLOCK_IRON_TRAPDOOR_CLOSE, SoundEvents.BLOCK_IRON_TRAPDOOR_OPEN,
            SoundEvents.BLOCK_STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.BLOCK_STONE_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.BLOCK_STONE_BUTTON_CLICK_OFF, SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON);

    public static final Block WARPED_NETHERRACK = registerBlock("warped_netherrack",
            new Block(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_STAIRS = registerBlock("warped_netherrack_stairs",
            new StairsBlock(WARPED_NETHERRACK.getDefaultState(), netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_SLAB = registerBlock("warped_netherrack_slab",
            new SlabBlock(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_WALL = registerBlock("warped_netherrack_wall",
            new WallBlock(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_BUTTON = registerBlock("warped_netherrack_button",
            new ButtonBlock(BlockSetType.STONE, 10, netherrackSettings(Blocks.STONE_BUTTON)));
    public static final Block WARPED_NETHERRACK_PLATE = registerBlock("warped_netherrack_pressure_plate",
            new PressurePlateBlock(WARPED_NETHERRACK_SET, netherrackSettings(Blocks.TUFF)));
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
            new ButtonBlock(BlockSetType.STONE, 10, netherrackSettings(Blocks.STONE_BUTTON)));
    public static final Block POLISHED_WARPED_NETHERRACK_PLATE = registerBlock("polished_warped_netherrack_pressure_plate",
            new PressurePlateBlock(WARPED_NETHERRACK_SET, netherrackSettings(Blocks.TUFF)));


    public static final Block WARPED_NETHERRACK_BRICKS = registerBlock("warped_netherrack_bricks",
            new Block(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_BRICK_STAIRS = registerBlock("warped_netherrack_brick_stairs",
            new StairsBlock(WARPED_NETHERRACK_BRICKS.getDefaultState(), netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_BRICK_SLAB = registerBlock("warped_netherrack_brick_slab",
            new SlabBlock(netherrackSettings(Blocks.TUFF)));
    public static final Block WARPED_NETHERRACK_BRICK_WALL = registerBlock("warped_netherrack_brick_wall",
            new WallBlock(netherrackSettings(Blocks.TUFF)));


    public static final Block WARPED_STONE = registerBlock("warped_stone",
            new Block(AbstractBlock.Settings.copy(Blocks.STONE).sounds(BlockSoundGroup.STONE)));


    private static AbstractBlock.Settings netherrackSettings(Block copyFrom) {
        return AbstractBlock.Settings.copy(copyFrom).sounds(BlockSoundGroup.NETHERRACK);
    }

    private static Block registerBlock(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(WarpedBlocks.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
        return Registry.register(Registries.BLOCK, Identifier.of(WarpedBlocks.MOD_ID, name), block);
    }

    public static void registerModBlocks() {
        WarpedBlocks.LOGGER.info("Registering ModBlocks for " + WarpedBlocks.MOD_ID);
    }
}
