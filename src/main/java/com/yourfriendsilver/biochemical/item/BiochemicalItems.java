package com.yourfriendsilver.biochemical.item;

import com.yourfriendsilver.biochemical.BiochemicalMod;
import com.yourfriendsilver.biochemical.block.BiochemicalBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public final class BiochemicalItems {
    public static final Item SHREDDER = registerBlockItem("shredder", BiochemicalBlocks.SHREDDER);
    public static final Item DRYER = registerBlockItem("dryer", BiochemicalBlocks.DRYER);
    public static final Item MILLER = registerBlockItem("miller", BiochemicalBlocks.MILLER);
    public static final Item FRACTIONATION_REACTOR = registerBlockItem("fractionation_reactor", BiochemicalBlocks.FRACTIONATION_REACTOR);
    public static final Item PYROLYSIS_RETORT = registerBlockItem("pyrolysis_retort", BiochemicalBlocks.PYROLYSIS_RETORT);
    public static final Item COARSE_BIOMASS = register("coarse_biomass");
    public static final Item DRY_BIOMASS = register("dry_biomass");
    public static final Item WOOD_FLOUR = register("wood_flour");
    public static final Item CELLULOSE_FIBER = register("cellulose_fiber");
    public static final Item HEMICELLULOSE_PULP = register("hemicellulose_pulp");
    public static final Item LIGNIN_RESIN = register("lignin_resin");
    public static final Item BIOMASS_EXTRACTIVES = register("biomass_extractives");
    public static final Item BIOCHAR = register("biochar");
    public static final Item OAK_BARK = register("oak_bark");
    public static final Item BIRCH_BARK = register("birch_bark");
    public static final Item SPRUCE_BARK = register("spruce_bark");
    public static final Item JUNGLE_BARK = register("jungle_bark");
    public static final Item DARK_OAK_BARK = register("dark_oak_bark");
    public static final Item ACACIA_BARK = register("acacia_bark");
    public static final Item CHERRY_BARK = register("cherry_bark");
    public static final Item MANGROVE_BARK = register("mangrove_bark");
    public static final Item PALE_OAK_BARK = register("pale_oak_bark");

    private BiochemicalItems() {
    }

    public static void initialize() {
    }

    private static Item register(String path) {
        Identifier id = Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, path);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        Item item = new Item(new Item.Properties().setId(key));

        return Registry.register(
            BuiltInRegistries.ITEM,
            id,
            item
        );
    }

    private static Item registerBlockItem(String path, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, path);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        Item item = new BlockItem(block, new Item.Properties().setId(key));

        return Registry.register(
            BuiltInRegistries.ITEM,
            id,
            item
        );
    }
}
