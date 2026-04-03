package com.yourfriendsilver.biochemical.item;

import com.yourfriendsilver.biochemical.BiochemicalMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class BiochemicalCreativeTabs {
    public static final CreativeModeTab BIOCHEMICAL = Registry.register(
        BuiltInRegistries.CREATIVE_MODE_TAB,
        Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, "biochemical"),
        CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
            .title(Component.translatable("itemGroup.biochemical"))
            .icon(() -> new ItemStack(BiochemicalItems.SHREDDER))
            .displayItems((parameters, output) -> {
                output.accept(BiochemicalItems.SHREDDER);
                output.accept(BiochemicalItems.DRYER);
                output.accept(BiochemicalItems.MILLER);
                output.accept(BiochemicalItems.FRACTIONATION_REACTOR);
                output.accept(BiochemicalItems.PYROLYSIS_RETORT);
                output.accept(BiochemicalItems.COARSE_BIOMASS);
                output.accept(BiochemicalItems.DRY_BIOMASS);
                output.accept(BiochemicalItems.WOOD_FLOUR);
                output.accept(BiochemicalItems.CELLULOSE_FIBER);
                output.accept(BiochemicalItems.HEMICELLULOSE_PULP);
                output.accept(BiochemicalItems.LIGNIN_RESIN);
                output.accept(BiochemicalItems.BIOMASS_EXTRACTIVES);
                output.accept(BiochemicalItems.BIOCHAR);
                output.accept(BiochemicalItems.OAK_BARK);
                output.accept(BiochemicalItems.BIRCH_BARK);
                output.accept(BiochemicalItems.SPRUCE_BARK);
                output.accept(BiochemicalItems.JUNGLE_BARK);
                output.accept(BiochemicalItems.DARK_OAK_BARK);
                output.accept(BiochemicalItems.ACACIA_BARK);
                output.accept(BiochemicalItems.CHERRY_BARK);
                output.accept(BiochemicalItems.MANGROVE_BARK);
                output.accept(BiochemicalItems.PALE_OAK_BARK);
            })
            .build()
    );

    private BiochemicalCreativeTabs() {
    }

    public static void initialize() {
    }
}
