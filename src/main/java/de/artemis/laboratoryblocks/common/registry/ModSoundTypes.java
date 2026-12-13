package de.artemis.laboratoryblocks.common.registry;

import de.artemis.laboratoryblocks.LaboratoryBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

public class ModSoundTypes {

    public static final ResourceKey<BlockSoundSet> LABORATORY_BLOCK = ResourceKey.create(
            Registries.BLOCK_SOUND_SET, Identifier.fromNamespaceAndPath(LaboratoryBlocks.MOD_ID, "laboratory_block"));
}
