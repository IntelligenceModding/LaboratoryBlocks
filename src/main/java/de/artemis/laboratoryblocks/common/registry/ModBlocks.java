package de.artemis.laboratoryblocks.common.registry;

import de.artemis.laboratoryblocks.LaboratoryBlocks;
import de.artemis.laboratoryblocks.common.block.LaboratoryBlock;
import de.artemis.laboratoryblocks.common.block.LaboratoryGlassBlock;
import de.artemis.laboratoryblocks.common.block.RedstoneControlledLaboratoryBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class ModBlocks {
    private static <T extends Block> RegistrySupplier<T> register(
            String name,
            Function<BlockBehaviour.Properties, T> blockFactory,
            UnaryOperator<BlockBehaviour.Properties> properties
    ) {
        Identifier id = id(name);
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);
        T block = Registry.register(BuiltInRegistries.BLOCK, id, blockFactory.apply(properties.apply(BlockBehaviour.Properties.of().setId(key))));
        ModItems.registerBlockItem(name, block);
        return new RegistrySupplier<>(id, block);
    }

    private static boolean never(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, EntityType<?> entityType) {
        return false;
    }

    private static boolean never(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    public static void register() {
    }

    public static final RegistrySupplier<DoorBlock> LABORATORY_DOOR = register("laboratory_door",
            properties -> new DoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<DoorBlock> MESH_LABORATORY_DOOR = register("mesh_laboratory_door",
            properties -> new DoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<DoorBlock> GLASS_LABORATORY_DOOR = register("glass_laboratory_door",
            properties -> new DoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<TrapDoorBlock> LABORATORY_TRAPDOOR = register("laboratory_trapdoor",
            properties -> new TrapDoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<TrapDoorBlock> MESH_LABORATORY_TRAPDOOR = register("mesh_laboratory_trapdoor",
            properties -> new TrapDoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<TrapDoorBlock> GLASS_LABORATORY_TRAPDOOR = register("glass_laboratory_trapdoor",
            properties -> new TrapDoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<LaboratoryBlock> LABORATORY_PILLAR = register("laboratory_pillar",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_LABORATORY_PILLAR.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_LABORATORY_PILLAR = register("glowing_laboratory_pillar",
            properties -> new LaboratoryBlock(() -> ModBlocks.LABORATORY_PILLAR.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_LABORATORY_PILLAR = register("dark_laboratory_pillar",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_LABORATORY_PILLAR.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_LABORATORY_PILLAR = register("glowing_dark_laboratory_pillar",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_LABORATORY_PILLAR.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> CLEAR_LABORATORY_SCREEN = register("clear_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_CLEAR_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_CLEAR_LABORATORY_SCREEN = register("glowing_clear_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.CLEAR_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> WAVE_LABORATORY_SCREEN = register("wave_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_WAVE_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_WAVE_LABORATORY_SCREEN = register("glowing_wave_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.WAVE_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> TEXT_LABORATORY_SCREEN = register("text_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_TEXT_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_TEXT_LABORATORY_SCREEN = register("glowing_text_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.TEXT_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> QUANTUM_LABORATORY_SCREEN = register("quantum_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_QUANTUM_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_QUANTUM_LABORATORY_SCREEN = register("glowing_quantum_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.QUANTUM_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<RedstoneControlledLaboratoryBlock> LABORATORY_FAN = register("laboratory_fan",
            properties -> new RedstoneControlledLaboratoryBlock(() -> ModBlocks.GLOWING_LABORATORY_FAN.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<RedstoneControlledLaboratoryBlock> GLOWING_LABORATORY_FAN = register("glowing_laboratory_fan",
            properties -> new RedstoneControlledLaboratoryBlock(() -> ModBlocks.LABORATORY_FAN.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<RedstoneControlledLaboratoryBlock> LABORATORY_FAN_REDSTONE_CONTROLLED = register("laboratory_fan_redstone_controlled",
            properties -> new RedstoneControlledLaboratoryBlock(() -> ModBlocks.GLOWING_LABORATORY_FAN_REDSTONE_CONTROLLED.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<RedstoneControlledLaboratoryBlock> GLOWING_LABORATORY_FAN_REDSTONE_CONTROLLED = register("glowing_laboratory_fan_redstone_controlled",
            properties -> new RedstoneControlledLaboratoryBlock(() -> ModBlocks.LABORATORY_FAN_REDSTONE_CONTROLLED.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> LEFT_INDICATING_BLUE_LABORATORY_BLOCK = register("left_indicating_blue_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_LEFT_INDICATING_BLUE_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_LEFT_INDICATING_BLUE_LABORATORY_BLOCK = register("glowing_left_indicating_blue_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.LEFT_INDICATING_BLUE_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> RIGHT_INDICATING_BLUE_LABORATORY_BLOCK = register("right_indicating_blue_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_RIGHT_INDICATING_BLUE_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_RIGHT_INDICATING_BLUE_LABORATORY_BLOCK = register("glowing_right_indicating_blue_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.RIGHT_INDICATING_BLUE_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> LEFT_INDICATING_RED_LABORATORY_BLOCK = register("left_indicating_red_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_LEFT_INDICATING_RED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_LEFT_INDICATING_RED_LABORATORY_BLOCK = register("glowing_left_indicating_red_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.LEFT_INDICATING_RED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> RIGHT_INDICATING_RED_LABORATORY_BLOCK = register("right_indicating_red_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_RIGHT_INDICATING_RED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_RIGHT_INDICATING_RED_LABORATORY_BLOCK = register("glowing_right_indicating_red_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.RIGHT_INDICATING_RED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> LEFT_INDICATING_GREEN_LABORATORY_BLOCK = register("left_indicating_green_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_LEFT_INDICATING_GREEN_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_LEFT_INDICATING_GREEN_LABORATORY_BLOCK = register("glowing_left_indicating_green_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.LEFT_INDICATING_GREEN_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> RIGHT_INDICATING_GREEN_LABORATORY_BLOCK = register("right_indicating_green_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_RIGHT_INDICATING_GREEN_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_RIGHT_INDICATING_GREEN_LABORATORY_BLOCK = register("glowing_right_indicating_green_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.RIGHT_INDICATING_GREEN_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> LABORATORY_VENT = register("laboratory_vent",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_LABORATORY_VENT.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_LABORATORY_VENT = register("glowing_laboratory_vent",
            properties -> new LaboratoryBlock(() -> ModBlocks.LABORATORY_VENT.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> LABORATORY_BLOCK = register("laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_LABORATORY_BLOCK = register("glowing_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_LABORATORY_BLOCK = register("dark_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_LABORATORY_BLOCK = register("glowing_dark_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> REINFORCED_LABORATORY_BLOCK = register("reinforced_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_REINFORCED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_REINFORCED_LABORATORY_BLOCK = register("glowing_reinforced_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.REINFORCED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> LABORATORY_TILES = register("laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_LABORATORY_TILES.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_LABORATORY_TILES = register("glowing_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.LABORATORY_TILES.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> GRAY_LABORATORY_TILES = register("gray_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_GRAY_LABORATORY_TILES.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_GRAY_LABORATORY_TILES = register("glowing_gray_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GRAY_LABORATORY_TILES.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> MIXED_LABORATORY_TILES = register("mixed_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_MIXED_LABORATORY_TILES.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_MIXED_LABORATORY_TILES = register("glowing_mixed_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.MIXED_LABORATORY_TILES.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> OAK_LABORATORY_FLOOR = register("oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_OAK_LABORATORY_FLOOR = register("glowing_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> OAK_LABORATORY_TILES = register("oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_OAK_LABORATORY_TILES = register("glowing_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> SPRUCE_LABORATORY_FLOOR = register("spruce_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_SPRUCE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_SPRUCE_LABORATORY_FLOOR = register("glowing_spruce_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.SPRUCE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> SPRUCE_LABORATORY_TILES = register("spruce_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_SPRUCE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_SPRUCE_LABORATORY_TILES = register("glowing_spruce_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.SPRUCE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> POPLAR_LABORATORY_FLOOR = register("poplar_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_POPLAR_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_POPLAR_LABORATORY_FLOOR = register("glowing_poplar_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.POPLAR_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> POPLAR_LABORATORY_TILES = register("poplar_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_POPLAR_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_POPLAR_LABORATORY_TILES = register("glowing_poplar_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.POPLAR_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> BIRCH_LABORATORY_FLOOR = register("birch_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_BIRCH_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_BIRCH_LABORATORY_FLOOR = register("glowing_birch_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.BIRCH_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> BIRCH_LABORATORY_TILES = register("birch_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_BIRCH_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_BIRCH_LABORATORY_TILES = register("glowing_birch_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.BIRCH_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_OAK_LABORATORY_FLOOR = register("dark_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_OAK_LABORATORY_FLOOR = register("glowing_dark_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_OAK_LABORATORY_TILES = register("dark_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_OAK_LABORATORY_TILES = register("glowing_dark_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> PALE_OAK_LABORATORY_FLOOR = register("pale_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_PALE_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_PALE_OAK_LABORATORY_FLOOR = register("glowing_pale_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.PALE_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> PALE_OAK_LABORATORY_TILES = register("pale_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_PALE_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_PALE_OAK_LABORATORY_TILES = register("glowing_pale_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.PALE_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> JUNGLE_LABORATORY_FLOOR = register("jungle_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_JUNGLE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_JUNGLE_LABORATORY_FLOOR = register("glowing_jungle_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.JUNGLE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> JUNGLE_LABORATORY_TILES = register("jungle_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_JUNGLE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_JUNGLE_LABORATORY_TILES = register("glowing_jungle_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.JUNGLE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> ACACIA_LABORATORY_FLOOR = register("acacia_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_ACACIA_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_ACACIA_LABORATORY_FLOOR = register("glowing_acacia_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.ACACIA_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> ACACIA_LABORATORY_TILES = register("acacia_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_ACACIA_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_ACACIA_LABORATORY_TILES = register("glowing_acacia_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.ACACIA_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> MANGROVE_LABORATORY_FLOOR = register("mangrove_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_MANGROVE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_MANGROVE_LABORATORY_FLOOR = register("glowing_mangrove_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.MANGROVE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> MANGROVE_LABORATORY_TILES = register("mangrove_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_MANGROVE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_MANGROVE_LABORATORY_TILES = register("glowing_mangrove_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.MANGROVE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> CHERRY_LABORATORY_FLOOR = register("cherry_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_CHERRY_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.CHERRY_WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_CHERRY_LABORATORY_FLOOR = register("glowing_cherry_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.CHERRY_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.CHERRY_WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> CHERRY_LABORATORY_TILES = register("cherry_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_CHERRY_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.CHERRY_WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_CHERRY_LABORATORY_TILES = register("glowing_cherry_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.CHERRY_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.CHERRY_WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> BAMBOO_LABORATORY_FLOOR = register("bamboo_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_BAMBOO_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.BAMBOO_WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_BAMBOO_LABORATORY_FLOOR = register("glowing_bamboo_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.BAMBOO_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.BAMBOO_WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> BAMBOO_LABORATORY_TILES = register("bamboo_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_BAMBOO_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.BAMBOO_WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_BAMBOO_LABORATORY_TILES = register("glowing_bamboo_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.BAMBOO_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.BAMBOO_WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> CRIMSON_LABORATORY_FLOOR = register("crimson_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_CRIMSON_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_CRIMSON_LABORATORY_FLOOR = register("glowing_crimson_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.CRIMSON_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> CRIMSON_LABORATORY_TILES = register("crimson_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_CRIMSON_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_CRIMSON_LABORATORY_TILES = register("glowing_crimson_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.CRIMSON_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> WARPED_LABORATORY_FLOOR = register("warped_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_WARPED_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_WARPED_LABORATORY_FLOOR = register("glowing_warped_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.WARPED_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryBlock> WARPED_LABORATORY_TILES = register("warped_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_WARPED_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_WARPED_LABORATORY_TILES = register("glowing_warped_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.WARPED_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(state -> 14));

    public static final RegistrySupplier<LaboratoryGlassBlock> LABORATORY_GLASS = register("laboratory_glass",
            properties -> new LaboratoryGlassBlock(() -> ModBlocks.GLOWING_LABORATORY_GLASS.get(), properties),
            properties -> properties.strength(0.3F).sound(BlockSoundSets.GLASS).noOcclusion()
                    .isValidSpawn(ModBlocks::never).isRedstoneConductor(ModBlocks::never)
                    .isSuffocating(ModBlocks::never).isViewBlocking((state, level, pos, bounds) -> false));

    public static final RegistrySupplier<LaboratoryGlassBlock> GLOWING_LABORATORY_GLASS = register("glowing_laboratory_glass",
            properties -> new LaboratoryGlassBlock(() -> ModBlocks.LABORATORY_GLASS.get(), properties),
            properties -> properties.strength(0.3F).sound(BlockSoundSets.GLASS).noOcclusion()
                    .isValidSpawn(ModBlocks::never).isRedstoneConductor(ModBlocks::never)
                    .isSuffocating(ModBlocks::never).isViewBlocking((state, level, pos, bounds) -> false).lightLevel(state -> 14));

    public static final RegistrySupplier<DoorBlock> DARK_LABORATORY_DOOR = register("dark_laboratory_door",
            properties -> new DoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<DoorBlock> DARK_MESH_LABORATORY_DOOR = register("dark_mesh_laboratory_door",
            properties -> new DoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<DoorBlock> DARK_GLASS_LABORATORY_DOOR = register("dark_glass_laboratory_door",
            properties -> new DoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<TrapDoorBlock> DARK_LABORATORY_TRAPDOOR = register("dark_laboratory_trapdoor",
            properties -> new TrapDoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<TrapDoorBlock> DARK_MESH_LABORATORY_TRAPDOOR = register("dark_mesh_laboratory_trapdoor",
            properties -> new TrapDoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<TrapDoorBlock> DARK_GLASS_LABORATORY_TRAPDOOR = register("dark_glass_laboratory_trapdoor",
            properties -> new TrapDoorBlock(ModBlockSetTypes.LABORATORY, properties),
            properties -> properties.strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED));

    public static final RegistrySupplier<LaboratoryBlock> DARK_CLEAR_LABORATORY_SCREEN = register("dark_clear_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_CLEAR_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_CLEAR_LABORATORY_SCREEN = register("glowing_dark_clear_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_CLEAR_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_WAVE_LABORATORY_SCREEN = register("dark_wave_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_WAVE_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_WAVE_LABORATORY_SCREEN = register("glowing_dark_wave_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_WAVE_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_TEXT_LABORATORY_SCREEN = register("dark_text_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_TEXT_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_TEXT_LABORATORY_SCREEN = register("glowing_dark_text_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_TEXT_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_QUANTUM_LABORATORY_SCREEN = register("dark_quantum_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_QUANTUM_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_QUANTUM_LABORATORY_SCREEN = register("glowing_dark_quantum_laboratory_screen",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_QUANTUM_LABORATORY_SCREEN.get(), properties),
            properties -> properties.strength(1.25F, 1.5F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<RedstoneControlledLaboratoryBlock> DARK_LABORATORY_FAN = register("dark_laboratory_fan",
            properties -> new RedstoneControlledLaboratoryBlock(() -> ModBlocks.GLOWING_DARK_LABORATORY_FAN.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<RedstoneControlledLaboratoryBlock> GLOWING_DARK_LABORATORY_FAN = register("glowing_dark_laboratory_fan",
            properties -> new RedstoneControlledLaboratoryBlock(() -> ModBlocks.DARK_LABORATORY_FAN.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<RedstoneControlledLaboratoryBlock> DARK_LABORATORY_FAN_REDSTONE_CONTROLLED = register("dark_laboratory_fan_redstone_controlled",
            properties -> new RedstoneControlledLaboratoryBlock(() -> ModBlocks.GLOWING_DARK_LABORATORY_FAN_REDSTONE_CONTROLLED.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<RedstoneControlledLaboratoryBlock> GLOWING_DARK_LABORATORY_FAN_REDSTONE_CONTROLLED = register("glowing_dark_laboratory_fan_redstone_controlled",
            properties -> new RedstoneControlledLaboratoryBlock(() -> ModBlocks.DARK_LABORATORY_FAN_REDSTONE_CONTROLLED.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_LEFT_INDICATING_BLUE_LABORATORY_BLOCK = register("dark_left_indicating_blue_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_LEFT_INDICATING_BLUE_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_LEFT_INDICATING_BLUE_LABORATORY_BLOCK = register("glowing_dark_left_indicating_blue_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_LEFT_INDICATING_BLUE_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_RIGHT_INDICATING_BLUE_LABORATORY_BLOCK = register("dark_right_indicating_blue_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_RIGHT_INDICATING_BLUE_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_RIGHT_INDICATING_BLUE_LABORATORY_BLOCK = register("glowing_dark_right_indicating_blue_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_RIGHT_INDICATING_BLUE_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_LEFT_INDICATING_RED_LABORATORY_BLOCK = register("dark_left_indicating_red_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_LEFT_INDICATING_RED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_LEFT_INDICATING_RED_LABORATORY_BLOCK = register("glowing_dark_left_indicating_red_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_LEFT_INDICATING_RED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_RIGHT_INDICATING_RED_LABORATORY_BLOCK = register("dark_right_indicating_red_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_RIGHT_INDICATING_RED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_RIGHT_INDICATING_RED_LABORATORY_BLOCK = register("glowing_dark_right_indicating_red_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_RIGHT_INDICATING_RED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_LEFT_INDICATING_GREEN_LABORATORY_BLOCK = register("dark_left_indicating_green_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_LEFT_INDICATING_GREEN_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_LEFT_INDICATING_GREEN_LABORATORY_BLOCK = register("glowing_dark_left_indicating_green_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_LEFT_INDICATING_GREEN_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_RIGHT_INDICATING_GREEN_LABORATORY_BLOCK = register("dark_right_indicating_green_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_RIGHT_INDICATING_GREEN_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_RIGHT_INDICATING_GREEN_LABORATORY_BLOCK = register("glowing_dark_right_indicating_green_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_RIGHT_INDICATING_GREEN_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_LABORATORY_VENT = register("dark_laboratory_vent",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_LABORATORY_VENT.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_LABORATORY_VENT = register("glowing_dark_laboratory_vent",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_LABORATORY_VENT.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_REINFORCED_LABORATORY_BLOCK = register("dark_reinforced_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_REINFORCED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_REINFORCED_LABORATORY_BLOCK = register("glowing_dark_reinforced_laboratory_block",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_REINFORCED_LABORATORY_BLOCK.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_LABORATORY_TILES = register("dark_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_LABORATORY_TILES.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_LABORATORY_TILES = register("glowing_dark_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_LABORATORY_TILES.get(), properties),
            properties -> properties.strength(2.5F, 3.0F).sound(ModSoundTypes.LABORATORY_BLOCK).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARKENED_OAK_LABORATORY_FLOOR = register("darkened_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARKENED_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARKENED_OAK_LABORATORY_FLOOR = register("glowing_darkened_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARKENED_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARKENED_OAK_LABORATORY_TILES = register("darkened_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARKENED_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARKENED_OAK_LABORATORY_TILES = register("glowing_darkened_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARKENED_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_SPRUCE_LABORATORY_FLOOR = register("dark_spruce_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_SPRUCE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_SPRUCE_LABORATORY_FLOOR = register("glowing_dark_spruce_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_SPRUCE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_SPRUCE_LABORATORY_TILES = register("dark_spruce_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_SPRUCE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_SPRUCE_LABORATORY_TILES = register("glowing_dark_spruce_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_SPRUCE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_POPLAR_LABORATORY_FLOOR = register("dark_poplar_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_POPLAR_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_POPLAR_LABORATORY_FLOOR = register("glowing_dark_poplar_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_POPLAR_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_POPLAR_LABORATORY_TILES = register("dark_poplar_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_POPLAR_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_POPLAR_LABORATORY_TILES = register("glowing_dark_poplar_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_POPLAR_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_BIRCH_LABORATORY_FLOOR = register("dark_birch_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_BIRCH_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_BIRCH_LABORATORY_FLOOR = register("glowing_dark_birch_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_BIRCH_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_BIRCH_LABORATORY_TILES = register("dark_birch_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_BIRCH_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_BIRCH_LABORATORY_TILES = register("glowing_dark_birch_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_BIRCH_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_DARK_OAK_LABORATORY_FLOOR = register("dark_dark_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_DARK_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_DARK_OAK_LABORATORY_FLOOR = register("glowing_dark_dark_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_DARK_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_DARK_OAK_LABORATORY_TILES = register("dark_dark_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_DARK_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_DARK_OAK_LABORATORY_TILES = register("glowing_dark_dark_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_DARK_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_PALE_OAK_LABORATORY_FLOOR = register("dark_pale_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_PALE_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_PALE_OAK_LABORATORY_FLOOR = register("glowing_dark_pale_oak_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_PALE_OAK_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_PALE_OAK_LABORATORY_TILES = register("dark_pale_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_PALE_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_PALE_OAK_LABORATORY_TILES = register("glowing_dark_pale_oak_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_PALE_OAK_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_JUNGLE_LABORATORY_FLOOR = register("dark_jungle_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_JUNGLE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_JUNGLE_LABORATORY_FLOOR = register("glowing_dark_jungle_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_JUNGLE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_JUNGLE_LABORATORY_TILES = register("dark_jungle_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_JUNGLE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_JUNGLE_LABORATORY_TILES = register("glowing_dark_jungle_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_JUNGLE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_ACACIA_LABORATORY_FLOOR = register("dark_acacia_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_ACACIA_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_ACACIA_LABORATORY_FLOOR = register("glowing_dark_acacia_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_ACACIA_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_ACACIA_LABORATORY_TILES = register("dark_acacia_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_ACACIA_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_ACACIA_LABORATORY_TILES = register("glowing_dark_acacia_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_ACACIA_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_MANGROVE_LABORATORY_FLOOR = register("dark_mangrove_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_MANGROVE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_MANGROVE_LABORATORY_FLOOR = register("glowing_dark_mangrove_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_MANGROVE_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_MANGROVE_LABORATORY_TILES = register("dark_mangrove_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_MANGROVE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_MANGROVE_LABORATORY_TILES = register("glowing_dark_mangrove_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_MANGROVE_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_CHERRY_LABORATORY_FLOOR = register("dark_cherry_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_CHERRY_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.CHERRY_WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_CHERRY_LABORATORY_FLOOR = register("glowing_dark_cherry_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_CHERRY_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.CHERRY_WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_CHERRY_LABORATORY_TILES = register("dark_cherry_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_CHERRY_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.CHERRY_WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_CHERRY_LABORATORY_TILES = register("glowing_dark_cherry_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_CHERRY_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.CHERRY_WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_BAMBOO_LABORATORY_FLOOR = register("dark_bamboo_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_BAMBOO_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.BAMBOO_WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_BAMBOO_LABORATORY_FLOOR = register("glowing_dark_bamboo_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_BAMBOO_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.BAMBOO_WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_BAMBOO_LABORATORY_TILES = register("dark_bamboo_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_BAMBOO_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.BAMBOO_WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_BAMBOO_LABORATORY_TILES = register("glowing_dark_bamboo_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_BAMBOO_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.BAMBOO_WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_CRIMSON_LABORATORY_FLOOR = register("dark_crimson_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_CRIMSON_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_CRIMSON_LABORATORY_FLOOR = register("glowing_dark_crimson_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_CRIMSON_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_CRIMSON_LABORATORY_TILES = register("dark_crimson_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_CRIMSON_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_CRIMSON_LABORATORY_TILES = register("glowing_dark_crimson_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_CRIMSON_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_WARPED_LABORATORY_FLOOR = register("dark_warped_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_WARPED_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_WARPED_LABORATORY_FLOOR = register("glowing_dark_warped_laboratory_floor",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_WARPED_LABORATORY_FLOOR.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryBlock> DARK_WARPED_LABORATORY_TILES = register("dark_warped_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.GLOWING_DARK_WARPED_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD));

    public static final RegistrySupplier<LaboratoryBlock> GLOWING_DARK_WARPED_LABORATORY_TILES = register("glowing_dark_warped_laboratory_tiles",
            properties -> new LaboratoryBlock(() -> ModBlocks.DARK_WARPED_LABORATORY_TILES.get(), properties),
            properties -> properties.ignitedByLava().strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD).lightLevel(_ -> 14));

    public static final RegistrySupplier<LaboratoryGlassBlock> DARK_LABORATORY_GLASS = register("dark_laboratory_glass",
            properties -> new LaboratoryGlassBlock(() -> ModBlocks.GLOWING_DARK_LABORATORY_GLASS.get(), properties),
            properties -> properties.strength(0.3F).sound(BlockSoundSets.GLASS).noOcclusion()
                    .isValidSpawn(ModBlocks::never).isRedstoneConductor(ModBlocks::never)
                    .isSuffocating(ModBlocks::never).isViewBlocking((_, _, _, _) -> false));

    public static final RegistrySupplier<LaboratoryGlassBlock> GLOWING_DARK_LABORATORY_GLASS = register("glowing_dark_laboratory_glass",
            properties -> new LaboratoryGlassBlock(() -> ModBlocks.DARK_LABORATORY_GLASS.get(), properties),
            properties -> properties.strength(0.3F).sound(BlockSoundSets.GLASS).noOcclusion()
                    .isValidSpawn(ModBlocks::never).isRedstoneConductor(ModBlocks::never)
                    .isSuffocating(ModBlocks::never).isViewBlocking((_, _, _, _) -> false).lightLevel(_ -> 14));
    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(LaboratoryBlocks.MOD_ID, path);
    }
}
