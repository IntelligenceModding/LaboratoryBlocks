package de.artemis.laboratoryblocks.common.registry;

import de.artemis.artemiscore.book.GuideBookItem;
import de.artemis.laboratoryblocks.LaboratoryBlocks;
import de.artemis.laboratoryblocks.common.item.ConfigurationToolItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class ModItems {
    private static final List<RegistrySupplier<? extends Item>> ENTRIES = new ArrayList<>();
    public static final List<RegistrySupplier<? extends Item>> ITEMS = Collections.unmodifiableList(ENTRIES);

    private static <T extends Item> RegistrySupplier<T> register(String name, Function<Item.Properties, T> itemFactory, UnaryOperator<Item.Properties> properties) {
        ResourceLocation id = id(name);
        T item = Registry.register(BuiltInRegistries.ITEM, id, itemFactory.apply(properties.apply(new Item.Properties())));
        RegistrySupplier<T> entry = new RegistrySupplier<>(id, item);
        ENTRIES.add(entry);
        return entry;
    }

    static RegistrySupplier<BlockItem> registerBlockItem(String name, Block block) {
        return register(name, properties -> new BlockItem(block, properties), UnaryOperator.identity());
    }

    public static void register() {
    }

    public static final RegistrySupplier<Item> IRON_SCREW = register("iron_screw",
            Item::new, UnaryOperator.identity());

    public static final RegistrySupplier<Item> GLOWSTONE_PARTICLES = register("glowstone_particles",
            Item::new, UnaryOperator.identity());

    public static final RegistrySupplier<Item> MUSIC_DISC_EXPLORATION = register("music_disc_exploration",
            properties -> new de.artemis.laboratoryblocks.common.item.LaboratoryMusicDiscItem(13, ModSoundEvents.MUSIC_DISC_EXPLORATION.get(), properties, 2688),
            properties -> properties.stacksTo(1).rarity(Rarity.UNCOMMON));

    public static final RegistrySupplier<Item> MUSIC_DISC_PONDERING_THE_COSMOS = register("music_disc_pondering_the_cosmos",
            properties -> new de.artemis.laboratoryblocks.common.item.LaboratoryMusicDiscItem(14, ModSoundEvents.MUSIC_DISC_PONDERING_THE_COSMOS.get(), properties, 6155),
            properties -> properties.stacksTo(1).rarity(Rarity.UNCOMMON));

    public static final RegistrySupplier<ConfigurationToolItem> CONFIGURATION_TOOL = register("configuration_tool",
            ConfigurationToolItem::new, properties -> properties.durability(640).rarity(Rarity.UNCOMMON));

    public static final RegistrySupplier<GuideBookItem> LABORATORY_GUIDE = register("laboratory_guide",
            properties -> new GuideBookItem(new ResourceLocation(LaboratoryBlocks.MOD_ID, "laboratory_guide"), properties),
            properties -> properties.stacksTo(1));

    private static ResourceLocation id(String path) {
        return new ResourceLocation(LaboratoryBlocks.MOD_ID, path);
    }
}
