package com.yourfriendsilver.biochemical.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public final class BiochemicalConfigManager {
    private static final Logger LOGGER = LoggerFactory.getLogger("Biochemical Config");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("biochemical.json");

    private static BiochemicalConfig config = new BiochemicalConfig();

    private BiochemicalConfigManager() {
    }

    public static BiochemicalConfig getConfig() {
        return config;
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            save();
            return;
        }

        try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
            BiochemicalConfig loaded = GSON.fromJson(reader, BiochemicalConfig.class);
            config = loaded != null ? loaded : new BiochemicalConfig();
        } catch (IOException | JsonIOException | JsonSyntaxException exception) {
            LOGGER.warn("Failed to load Biochemical config, using defaults.", exception);
            config = new BiochemicalConfig();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(config, writer);
            }
        } catch (IOException exception) {
            LOGGER.warn("Failed to save Biochemical config.", exception);
        }
    }
}