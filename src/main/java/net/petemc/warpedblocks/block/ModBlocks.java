package net.petemc.warpedblocks.block;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.petemc.warpedblocks.WarpedBlocks;
import net.petemc.warpedblocks.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(WarpedBlocks.MOD_ID);

    // Like BlockSetType.STONE, but pressure plates react to everything (items too), as in 1.20.1
    private static final BlockSetType WARPED_NETHERRACK_SET = new BlockSetType("warped_netherrack", true, true, false,
            BlockSetType.PressurePlateSensitivity.EVERYTHING, SoundType.NETHERRACK,
            SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN, SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN,
            SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF, SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON);

    public static final DeferredBlock<Block> WARPED_NETHERRACK = registerBlock("warped_netherrack",
            () -> new Block(netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> WARPED_NETHERRACK_STAIRS = registerBlock("warped_netherrack_stairs",
            () -> new StairBlock(ModBlocks.WARPED_NETHERRACK.get().defaultBlockState(), netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> WARPED_NETHERRACK_SLAB = registerBlock("warped_netherrack_slab",
            () -> new SlabBlock(netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> WARPED_NETHERRACK_WALL = registerBlock("warped_netherrack_wall",
            () -> new WallBlock(netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> WARPED_NETHERRACK_BUTTON = registerBlock("warped_netherrack_button",
            () -> new ButtonBlock(BlockSetType.STONE, 10, netherrackProperties(Blocks.STONE_BUTTON)));
    public static final DeferredBlock<Block> WARPED_NETHERRACK_PLATE = registerBlock("warped_netherrack_pressure_plate",
            () -> new PressurePlateBlock(WARPED_NETHERRACK_SET, netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> CHISELED_WARPED_NETHERRACK = registerBlock("chiseled_warped_netherrack",
            () -> new RotatedPillarBlock(netherrackProperties(Blocks.TUFF)));


    public static final DeferredBlock<Block> POLISHED_WARPED_NETHERRACK = registerBlock("polished_warped_netherrack",
            () -> new Block(netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> POLISHED_WARPED_NETHERRACK_STAIRS = registerBlock("polished_warped_netherrack_stairs",
            () -> new StairBlock(ModBlocks.POLISHED_WARPED_NETHERRACK.get().defaultBlockState(), netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> POLISHED_WARPED_NETHERRACK_SLAB = registerBlock("polished_warped_netherrack_slab",
            () -> new SlabBlock(netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> POLISHED_WARPED_NETHERRACK_WALL = registerBlock("polished_warped_netherrack_wall",
            () -> new WallBlock(netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> POLISHED_WARPED_NETHERRACK_BUTTON = registerBlock("polished_warped_netherrack_button",
            () -> new ButtonBlock(BlockSetType.STONE, 10, netherrackProperties(Blocks.STONE_BUTTON)));
    public static final DeferredBlock<Block> POLISHED_WARPED_NETHERRACK_PLATE = registerBlock("polished_warped_netherrack_pressure_plate",
            () -> new PressurePlateBlock(WARPED_NETHERRACK_SET, netherrackProperties(Blocks.TUFF)));


    public static final DeferredBlock<Block> WARPED_NETHERRACK_BRICKS = registerBlock("warped_netherrack_bricks",
            () -> new Block(netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> WARPED_NETHERRACK_BRICK_STAIRS = registerBlock("warped_netherrack_brick_stairs",
            () -> new StairBlock(ModBlocks.WARPED_NETHERRACK_BRICKS.get().defaultBlockState(), netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> WARPED_NETHERRACK_BRICK_SLAB = registerBlock("warped_netherrack_brick_slab",
            () -> new SlabBlock(netherrackProperties(Blocks.TUFF)));
    public static final DeferredBlock<Block> WARPED_NETHERRACK_BRICK_WALL = registerBlock("warped_netherrack_brick_wall",
            () -> new WallBlock(netherrackProperties(Blocks.TUFF)));


    public static final DeferredBlock<Block> WARPED_STONE = registerBlock("warped_stone",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.STONE)));


    private static BlockBehaviour.Properties netherrackProperties(Block copyFrom) {
        return BlockBehaviour.Properties.ofFullCopy(copyFrom).sound(SoundType.NETHERRACK);
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
