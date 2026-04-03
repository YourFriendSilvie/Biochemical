package com.yourfriendsilver.biochemical.item;

import com.yourfriendsilver.biochemical.BiochemicalMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class BiochemicalItems {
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
}