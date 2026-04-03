package com.yourfriendsilver.biochemical.block.entity;

import com.yourfriendsilver.biochemical.BiochemicalMod;
import com.yourfriendsilver.biochemical.block.BiochemicalBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class BiochemicalBlockEntities {
    public static final BlockEntityType<PyrolysisRetortBlockEntity> PYROLYSIS_RETORT = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, "pyrolysis_retort"),
        FabricBlockEntityTypeBuilder.create(PyrolysisRetortBlockEntity::new, BiochemicalBlocks.PYROLYSIS_RETORT).build()
    );

    private BiochemicalBlockEntities() {
    }

    public static void initialize() {
    }
}
