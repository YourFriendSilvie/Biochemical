package com.yourfriendsilver.biochemical.block;

import com.yourfriendsilver.biochemical.BiochemicalMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class BiochemicalBlocks {
    public static final Block SHREDDER = register("shredder",
        new ShredderBlock(createProperties("shredder", 3.0F, SoundType.METAL)));
    public static final Block DRYER = register("dryer",
        new DryerBlock(createProperties("dryer", 2.5F, SoundType.METAL)));
    public static final Block MILLER = register("miller",
        new MillerBlock(createProperties("miller", 3.0F, SoundType.STONE)));
    public static final Block FRACTIONATION_REACTOR = register("fractionation_reactor",
        new FractionationReactorBlock(createProperties("fractionation_reactor", 3.5F, SoundType.COPPER)));
    public static final Block PYROLYSIS_RETORT = register("pyrolysis_retort",
        new PyrolysisRetortBlock(createProperties("pyrolysis_retort", 2.5F, SoundType.WOOD)));

    private BiochemicalBlocks() {
    }

    public static void initialize() {
    }

    private static BlockBehaviour.Properties createProperties(String path, float strength, SoundType soundType) {
        Identifier id = Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, path);
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);
        return BlockBehaviour.Properties.of()
            .strength(strength)
            .sound(soundType)
            .setId(key);
    }

    private static Block register(String path, Block block) {
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, path), block);
    }
}
