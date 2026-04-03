package com.yourfriendsilver.biochemical.item;

import com.yourfriendsilver.biochemical.BiochemicalMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public final class BiochemicalItems {
    public static final Item OAK_BARK = register("oak_bark", new Item(new Item.Properties()));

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