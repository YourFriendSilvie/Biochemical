package com.yourfriendsilver.biochemical;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BiochemicalMod implements ModInitializer {
    public static final String MOD_ID = "biochemical";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Biochemical mod initialized for Fabric 26.1.1");
    }
}