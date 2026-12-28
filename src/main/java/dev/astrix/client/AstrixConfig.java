package dev.astrix.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public final class AstrixConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("astrix.json");

    private AstrixConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        try (Reader reader = Files.newBufferedReader(FILE)) {
            JsonObject root = GSON.fromJson(reader, JsonObject.class);
            if (root == null) return;
            JsonObject modules = root.has("modules") && root.get("modules").isJsonObject()
                    ? root.getAsJsonObject("modules") : new JsonObject();
            for (AstrixModule module : ModuleRegistry.all()) {
                if (modules.has(module.id())) {
                    module.setEnabledWithoutSaving(modules.get(module.id()).getAsBoolean());
                }
            }
        } catch (Exception exception) {
            System.err.println("[Astrix] Could not read config: " + exception.getMessage());
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            JsonObject root = new JsonObject();
            JsonObject modules = new JsonObject();
            for (AstrixModule module : ModuleRegistry.all()) {
                modules.addProperty(module.id(), module.enabled());
            }
            root.add("modules", modules);
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                GSON.toJson(root, writer);
            }
        } catch (Exception exception) {
            System.err.println("[Astrix] Could not save config: " + exception.getMessage());
        }
    }
}
