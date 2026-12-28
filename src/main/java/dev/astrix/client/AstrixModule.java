package dev.astrix.client;

public final class AstrixModule {
    private final String id;
    private final String name;
    private final String description;
    private final ModuleCategory category;
    private boolean enabled;

    public AstrixModule(String id, String name, String description, ModuleCategory category, boolean enabled) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.enabled = enabled;
    }

    public String id() { return id; }
    public String name() { return name; }
    public String description() { return description; }
    public ModuleCategory category() { return category; }
    public boolean enabled() { return enabled; }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        AstrixConfig.save();
    }

    void setEnabledWithoutSaving(boolean enabled) {
        this.enabled = enabled;
    }

    public void toggle() {
        setEnabled(!enabled);
    }
}
