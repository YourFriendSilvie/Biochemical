package com.yourfriendsilver.biochemical;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class BiochemicalTags {
    public static final TagKey<Item> BARK_ITEMS = itemTag("bark_items");
    public static final TagKey<Item> SHREDDER_LOW_YIELD_INPUTS = itemTag("shredder_low_yield_inputs");

    private BiochemicalTags() {
    }

    private static TagKey<Item> itemTag(String path) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, path));
    }
}
