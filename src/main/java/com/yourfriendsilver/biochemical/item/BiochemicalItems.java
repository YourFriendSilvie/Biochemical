package com.yourfriendsilver.biochemical.item;

import com.yourfriendsilver.biochemical.BiochemicalMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public final class BiochemicalItems {
    public static final Item OAK_BARK = register("oak_bark", new Item(new Item.Properties()));
    public static final Item BIRCH_BARK = register("birch_bark", new Item(new Item.Properties()));
    public static final Item SPRUCE_BARK = register("spruce_bark", new Item(new Item.Properties()));
    public static final Item JUNGLE_BARK = register("jungle_bark", new Item(new Item.Properties()));
    public static final Item DARK_OAK_BARK = register("dark_oak_bark", new Item(new Item.Properties()));
    public static final Item ACACIA_BARK = register("acacia_bark", new Item(new Item.Properties()));
    public static final Item CHERRY_BARK = register("cherry_bark", new Item(new Item.Properties()));
    public static final Item MANGROVE_BARK = register("mangrove_bark", new Item(new Item.Properties()));
    public static final Item PALE_OAK_BARK = register("pale_oak_bark", new Item(new Item.Properties()));

    private BiochemicalItems() {
    }

    public static void initialize() {
    }

    private static Item register(String path, Item item) {
        return Registry.register(
            BuiltInRegistries.ITEM,
            Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, path),
            item
        );
    }
}