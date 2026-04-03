package com.yourfriendsilver.biochemical.composition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;

public record CompositionData(float weightKg, Map<String, Float> components) {
    public CompositionData {
        components = Map.copyOf(components);
    }

    private static final Codec<CompositionData> OBJECT_CODEC = RecordCodecBuilder.create(instance -> instance.group(
        Codec.FLOAT.optionalFieldOf("weight_kg", 0.0F).forGetter(CompositionData::weightKg),
        Codec.unboundedMap(Codec.STRING, Codec.FLOAT).fieldOf("components").forGetter(CompositionData::components)
    ).apply(instance, CompositionData::new));

    private static final Codec<CompositionData> LEGACY_CODEC = Codec.unboundedMap(Codec.STRING, Codec.FLOAT)
        .xmap(components -> new CompositionData(0.0F, components), CompositionData::components);

    public static final Codec<CompositionData> CODEC = Codec.withAlternative(OBJECT_CODEC, LEGACY_CODEC);
}
