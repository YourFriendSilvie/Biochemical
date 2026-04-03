package com.yourfriendsilver.biochemical.composition;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.yourfriendsilver.biochemical.BiochemicalMod;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;

public final class CompositionManager extends SimpleJsonResourceReloadListener<CompositionManager.CompositionDefinition> implements IdentifiableResourceReloadListener {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Map<Item, CompositionData> COMPOSITIONS = new HashMap<>();
    private static final Codec<CompositionDefinition> DEFINITION_CODEC = Codec.unboundedMap(Identifier.CODEC, CompositionData.CODEC)
        .xmap(CompositionDefinition::new, CompositionDefinition::entries);

    public static final CompositionManager INSTANCE = new CompositionManager();

    private CompositionManager() {
        super(DEFINITION_CODEC, FileToIdConverter.json("compositions"));
    }

    public static CompositionData getComposition(Item item) {
        return COMPOSITIONS.get(item);
    }

    public static CompositionData getComposition(ItemStack stack) {
        CompositionData composition = stack.get(CompositionComponentTypes.COMPOSITION);
        if (composition != null) {
            return composition;
        }

        composition = getComposition(stack.getItem());
        if (composition != null) {
            stack.set(CompositionComponentTypes.COMPOSITION, composition);
        }

        return composition;
    }

    @Override
    protected void apply(Map<Identifier, CompositionDefinition> prepared, ResourceManager resourceManager, ProfilerFiller profiler) {
        COMPOSITIONS.clear();

        for (Map.Entry<Identifier, CompositionDefinition> entry : prepared.entrySet()) {
            if (!BiochemicalMod.MOD_ID.equals(entry.getKey().getNamespace())) {
                continue;
            }

            try {
                for (Map.Entry<Identifier, CompositionData> compositionEntry : entry.getValue().entries().entrySet()) {
                    Item item = BuiltInRegistries.ITEM.getValue(compositionEntry.getKey());
                    COMPOSITIONS.put(item, compositionEntry.getValue());
                }
            } catch (Exception exception) {
                LOGGER.error("Failed to load composition data from {}", entry.getKey(), exception);
            }
        }

        LOGGER.info("Loaded {} composition definitions", COMPOSITIONS.size());
    }

    @Override
    public Identifier getFabricId() {
        return Identifier.fromNamespaceAndPath(BiochemicalMod.MOD_ID, "compositions");
    }

    public record CompositionDefinition(Map<Identifier, CompositionData> entries) {
    }
}
