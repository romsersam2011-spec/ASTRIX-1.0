package dev.astrix.client;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleRegistry {
    private static final List<AstrixModule> MODULES = new ArrayList<>();

    static {
        add("fps_hud", "FPS Counter", "Shows your current frame rate.", ModuleCategory.VISUALS, true);
        add("coordinates_hud", "Coordinates", "Shows your XYZ position.", ModuleCategory.VISUALS, false);
        add("ping_hud", "Ping Display", "Shows your connection latency when available.", ModuleCategory.VISUALS, false);
        add("armor_hud", "Armor HUD", "Armor status overlay (coming in the next update).", ModuleCategory.VISUALS, false);
        add("potion_hud", "Potion HUD", "Effect timers (coming in the next update).", ModuleCategory.VISUALS, false);
        add("hit_particles", "Hit Particles", "Custom hit particles (coming in the next update).", ModuleCategory.VISUALS, false);
        add("custom_crosshair", "Custom Crosshair", "Crosshair editor (coming in the next update).", ModuleCategory.VISUALS, false);

        add("sodium_options", "Sodium Options", "Opens Sodium's options when Sodium is installed.", ModuleCategory.OPTIMIZATION, false);
        add("entity_culling", "Entity Culling", "Optional companion mod; install separately.", ModuleCategory.OPTIMIZATION, false);
        add("dynamic_fps", "Dynamic FPS", "Optional companion mod; install separately.", ModuleCategory.OPTIMIZATION, false);
        add("lithium", "Lithium", "Optional companion mod; install separately.", ModuleCategory.OPTIMIZATION, false);
        add("ferritecore", "FerriteCore", "Optional companion mod; install separately.", ModuleCategory.OPTIMIZATION, false);
        add("immediatelyfast", "ImmediatelyFast", "Optional companion mod; install separately.", ModuleCategory.OPTIMIZATION, false);
        add("iris", "Iris Shaders", "Optional companion mod; install separately.", ModuleCategory.OPTIMIZATION, false);

        add("zoom", "Zoom", "Simple camera zoom (coming in the next update).", ModuleCategory.GAMEPLAY, false);
        add("keystrokes", "Keystrokes", "Key display overlay (coming in the next update).", ModuleCategory.GAMEPLAY, false);
        add("cps_counter", "CPS Counter", "Click counter (coming in the next update).", ModuleCategory.GAMEPLAY, false);
        add("freelook", "Freelook", "Independent camera rotation (coming in the next update).", ModuleCategory.GAMEPLAY, false);
        add("screenshot_helper", "Screenshot Helper", "Convenience tools for screenshots (coming in the next update).", ModuleCategory.GAMEPLAY, false);
        add("compact_menu", "Compact Menu", "Use the compact Astrix layout.", ModuleCategory.INTERFACE, false);
    }

    private static void add(String id, String name, String description, ModuleCategory category, boolean defaultValue) {
        MODULES.add(new AstrixModule(id, name, description, category, defaultValue));
    }

    public static List<AstrixModule> all() {
        return Collections.unmodifiableList(MODULES);
    }

    public static List<AstrixModule> byCategory(ModuleCategory category) {
        return MODULES.stream().filter(module -> module.category() == category).toList();
    }

    public static AstrixModule get(String id) {
        return MODULES.stream().filter(module -> module.id().equals(id)).findFirst().orElse(null);
    }
}
