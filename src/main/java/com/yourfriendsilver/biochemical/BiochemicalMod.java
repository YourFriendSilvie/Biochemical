package com.yourfriendsilver.biochemical;

import com.yourfriendsilver.biochemical.composition.CompositionComponentTypes;
import com.yourfriendsilver.biochemical.composition.CompositionManager;
import com.yourfriendsilver.biochemical.block.BiochemicalBlocks;
import com.yourfriendsilver.biochemical.block.entity.BiochemicalBlockEntities;
import com.yourfriendsilver.biochemical.item.BiochemicalCreativeTabs;
import com.yourfriendsilver.biochemical.item.BiochemicalItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.server.packs.PackType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BiochemicalMod implements ModInitializer {
    public static final String MOD_ID = "biochemical";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        BiochemicalBlocks.initialize();
        BiochemicalBlockEntities.initialize();
        BiochemicalItems.initialize();
        BiochemicalCreativeTabs.initialize();
        CompositionComponentTypes.initialize();
        ResourceManagerHelper.get(PackType.SERVER_DATA).registerReloadListener(CompositionManager.INSTANCE);
        LOGGER.info("Biochemical mod initialized for Fabric 26.1.1");
    }
}
