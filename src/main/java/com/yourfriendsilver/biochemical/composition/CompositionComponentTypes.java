package com.yourfriendsilver.biochemical.composition;

import com.yourfriendsilver.biochemical.BiochemicalMod;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

public final class CompositionComponentTypes {
    public static final StreamCodec<RegistryFriendlyByteBuf, CompositionData> STREAM_CODEC = StreamCodec.composite(
        ByteBufCodecs.FLOAT,
        CompositionData::weightKg,
        ByteBufCodecs.map(
            java.util.HashMap::new,
            ByteBufCodecs.STRING_UTF8,
            ByteBufCodecs.FLOAT
        ),
        CompositionData::components,
        CompositionData::new
    );

    public static final DataComponentType<CompositionData> COMPOSITION = DataComponentType.<CompositionData>builder()
        .persistent(CompositionData.CODEC)
        .networkSynchronized(STREAM_CODEC)
        .build();

    private CompositionComponentTypes() {
    }

    public static void initialize() {
        net.minecraft.core.Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, "composition"),
            COMPOSITION
        );
    }
}
