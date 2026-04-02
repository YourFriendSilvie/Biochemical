package com.yourfriendsilver.biochemical.client;

import com.yourfriendsilver.biochemical.config.BiochemicalConfigManager;
import net.fabricmc.api.ClientModInitializer;

public class BiochemicalClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BiochemicalConfigManager.load();
    }
}