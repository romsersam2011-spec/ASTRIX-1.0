package dev.astrix.client;

public enum ModuleCategory {
    VISUALS("Visuals"),
    OPTIMIZATION("Optimization"),
    GAMEPLAY("Gameplay"),
    INTERFACE("Interface"),
    SETTINGS("Settings");

    private final String title;

    ModuleCategory(String title) { this.title = title; }

    public String title() { return title; }
}
