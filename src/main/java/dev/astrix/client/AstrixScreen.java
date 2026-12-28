package dev.astrix.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public final class AstrixScreen extends Screen {
    private static final int PURPLE = 0xFFB69CFF;
    private static final int PANEL = 0xF0181722;
    private static final int PANEL_LIGHT = 0xFF252331;
    private static final int MUTED = 0xFFAAA6B8;
    private ModuleCategory selected = ModuleCategory.VISUALS;
    private final List<Row> rows = new ArrayList<>();
    private int panelX, panelY, panelW, panelH;

    public AstrixScreen() {
        super(Component.literal("Astrix"));
    }

    @Override
    protected void init() {
        panelW = Math.min(650, width - 32);
        panelH = Math.min(390, height - 32);
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        renderBackground(g, mouseX, mouseY, delta);
        g.fill(0, 0, width, height, 0x99080610);

        g.fill(panelX, panelY, panelX + panelW, panelY + panelH, PANEL);
        g.fill(panelX, panelY, panelX + panelW, panelY + 3, PURPLE);
        g.fill(panelX + 1, panelY + 1, panelX + panelW - 1, panelY + 54, 0xFF1D1B29);

        g.drawString(font, "ASTRIX", panelX + 20, panelY + 17, PURPLE, false);
        g.drawString(font, "CLIENT  /  1.0.0", panelX + 95, panelY + 20, MUTED, false);
        g.drawString(font, "RIGHT SHIFT  •  CLOSE", panelX + panelW - 150, panelY + 20, MUTED, false);

        int navX = panelX + 14;
        int navY = panelY + 68;
        int navW = 132;
        int navH = 31;
        for (ModuleCategory category : ModuleCategory.values()) {
            boolean active = selected == category;
            g.fill(navX, navY, navX + navW, navY + navH, active ? 0xFF39304F : PANEL_LIGHT);
            if (active) g.fill(navX, navY, navX + 3, navY + navH, PURPLE);
            g.drawString(font, category.title(), navX + 12, navY + 11, active ? 0xFFFFFFFF : MUTED, false);
            navY += 38;
        }

        int contentX = panelX + 165;
        int contentY = panelY + 68;
        int contentW = panelW - 184;
        g.drawString(font, selected.title().toUpperCase(), contentX, contentY, 0xFFFFFFFF, false);
        g.drawString(font, "Click a module row to toggle it.", contentX, contentY + 17, MUTED, false);

        rows.clear();
        int y = contentY + 39;
        for (AstrixModule module : ModuleRegistry.byCategory(selected)) {
            if (y + 43 > panelY + panelH - 12) break;
            boolean hovered = mouseX >= contentX && mouseX <= contentX + contentW
                    && mouseY >= y && mouseY <= y + 36;
            g.fill(contentX, y, contentX + contentW, y + 36, hovered ? 0xFF302C40 : PANEL_LIGHT);
            g.drawString(font, module.name(), contentX + 10, y + 7, 0xFFF4F0FF, false);
            g.drawString(font, module.description(), contentX + 10, y + 20, MUTED, false);
            int toggleColor = module.enabled() ? 0xFF7658B8 : 0xFF4A4754;
            g.fill(contentX + contentW - 54, y + 8, contentX + contentW - 10, y + 28, toggleColor);
            String state = module.enabled() ? "ON" : "OFF";
            int textWidth = font.width(state);
            g.drawString(font, state, contentX + contentW - 32 - textWidth / 2, y + 14, 0xFFFFFFFF, false);
            rows.add(new Row(module, contentX, y, contentW, 36));
            y += 42;
        }

        g.drawString(font, "Settings are saved to .minecraft/config/astrix.json",
                panelX + 18, panelY + panelH - 17, MUTED, false);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        int navX = panelX + 14;
        int navY = panelY + 68;
        for (ModuleCategory category : ModuleCategory.values()) {
            if (inside(mouseX, mouseY, navX, navY, 132, 31)) {
                selected = category;
                return true;
            }
            navY += 38;
        }

        for (Row row : rows) {
            if (inside(mouseX, mouseY, row.x, row.y, row.width, row.height)) {
                row.module.toggle();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean inside(double x, double y, int rx, int ry, int rw, int rh) {
        return x >= rx && x <= rx + rw && y >= ry && y <= ry + rh;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 256 || keyCode == 344) {
            onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void onClose() {
        Minecraft.getInstance().setScreen(null);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private record Row(AstrixModule module, int x, int y, int width, int height) {}
}
