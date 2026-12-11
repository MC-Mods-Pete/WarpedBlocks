package net.petemc.warpedblocks.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.petemc.warpedblocks.WarpedBlocks;

import java.util.function.Function;

public class ModBlocks {
    // Like BlockSetType.STONE, but pressure plates react to everything (items too), as in 1.20.1
    private static final BlockSetType WARPED_NETHERRACK_SET = new BlockSetType(true, true, false,
            BlockSetType.PressurePlateSensitivity.EVERYTHING, BlockSoundSets.NETHERRACK,
            SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN, SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN,
            SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON);

    public static final Block WARPED_NETHERRACK = registerBlock("warped_netherrack",
            Block::new, netherrackProperties(Blocks.TUFF));
    public static final Block WARPED_NETHERRACK_STAIRS = registerBlock("warped_netherrack_stairs",
            p -> new StairBlock(WARPED_NETHERRACK.defaultBlockState(), p), netherrackProperties(Blocks.TUFF));
    public static final Block WARPED_NETHERRACK_SLAB = registerBlock("warped_netherrack_slab",
            SlabBlock::new, netherrackProperties(Blocks.TUFF));
    public static final Block WARPED_NETHERRACK_WALL = registerBlock("warped_netherrack_wall",
            WallBlock::new, netherrackProperties(Blocks.TUFF));
    public static final Block WARPED_NETHERRACK_BUTTON = registerBlock("warped_netherrack_button",
            p -> new ButtonBlock(BlockSetType.STONE, 10, p), netherrackProperties(Blocks.STONE_BUTTON));
    public static final Block WARPED_NETHERRACK_PLATE = registerBlock("warped_netherrack_pressure_plate",
            p -> new PressurePlateBlock(WARPED_NETHERRACK_SET, p), netherrackProperties(Blocks.TUFF));
    public static final Block CHISELED_WARPED_NETHERRACK = registerBlock("chiseled_warped_netherrack",
            RotatedPillarBlock::new, netherrackProperties(Blocks.TUFF));


    public static final Block POLISHED_WARPED_NETHERRACK = registerBlock("polished_warped_netherrack",
            Block::new, netherrackProperties(Blocks.TUFF));
    public static final Block POLISHED_WARPED_NETHERRACK_STAIRS = registerBlock("polished_warped_netherrack_stairs",
            p -> new StairBlock(POLISHED_WARPED_NETHERRACK.defaultBlockState(), p), netherrackProperties(Blocks.TUFF));
    public static final Block POLISHED_WARPED_NETHERRACK_SLAB = registerBlock("polished_warped_netherrack_slab",
            SlabBlock::new, netherrackProperties(Blocks.TUFF));
    public static final Block POLISHED_WARPED_NETHERRACK_WALL = registerBlock("polished_warped_netherrack_wall",
            WallBlock::new, netherrackProperties(Blocks.TUFF));
    public static final Block POLISHED_WARPED_NETHERRACK_BUTTON = registerBlock("polished_warped_netherrack_button",
            p -> new ButtonBlock(BlockSetType.STONE, 10, p), netherrackProperties(Blocks.STONE_BUTTON));
    public static final Block POLISHED_WARPED_NETHERRACK_PLATE = registerBlock("polished_warped_netherrack_pressure_plate",
            p -> new PressurePlateBlock(WARPED_NETHERRACK_SET, p), netherrackProperties(Blocks.TUFF));


    public static final Block WARPED_NETHERRACK_BRICKS = registerBlock("warped_netherrack_bricks",
            Block::new, netherrackProperties(Blocks.TUFF));
    public static final Block WARPED_NETHERRACK_BRICK_STAIRS = registerBlock("warped_netherrack_brick_stairs",
            p -> new StairBlock(WARPED_NETHERRACK_BRICKS.defaultBlockState(), p), netherrackProperties(Blocks.TUFF));
    public static final Block WARPED_NETHERRACK_BRICK_SLAB = registerBlock("warped_netherrack_brick_slab",
            SlabBlock::new, netherrackProperties(Blocks.TUFF));
    public static final Block WARPED_NETHERRACK_BRICK_WALL = registerBlock("warped_netherrack_brick_wall",
            WallBlock::new, netherrackProperties(Blocks.TUFF));


    // Hidden placeholder: no recipe, not in the creative tab
    public static final Block WARPED_STONE = registerBlock("warped_stone",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(BlockSoundSets.STONE));


    private static BlockBehaviour.Properties netherrackProperties(Block copyFrom) {
        return BlockBehaviour.Properties.ofFullCopy(copyFrom).sound(BlockSoundSets.NETHERRACK);
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> factory,
                                       BlockBehaviour.Properties properties) {
        Identifier id = Identifier.fromNamespaceAndPath(WarpedBlocks.MOD_ID, name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey, factory.apply(properties.setId(blockKey)));

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        Registry.register(BuiltInRegistries.ITEM, itemKey,
                new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));
        return block;
    }

    public static void registerModBlocks() {
        WarpedBlocks.LOGGER.info("Registering ModBlocks for " + WarpedBlocks.MOD_ID);
    }
}
