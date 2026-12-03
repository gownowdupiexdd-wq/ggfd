package com.oledmod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class OledScreen extends Screen {
    private static final int PANEL_W = 260;
    private static final int PANEL_H = 200;

    private ButtonWidget oledButton;

    public OledScreen() {
        super(Text.literal("OLED Monitor"));
    }

    @Override
    protected void init() {
        int left = (width - PANEL_W) / 2;
        int top = (height - PANEL_H) / 2;

        int y = top + 50;
        for (int hz : OledConfig.RATES) {
            addDrawableChild(ButtonWidget.builder(label(hz), b -> {
                OledConfig.hz = hz;
                OledMod.applyRefresh();
                clearAndInit();
            }).dimensions(left + 30, y, PANEL_W - 60, 20).build());
            y += 24;
        }

        oledButton = addDrawableChild(ButtonWidget.builder(oledLabel(), b -> {
            OledConfig.oled = !OledConfig.oled;
            OledConfig.save();
            b.setMessage(oledLabel());
        }).dimensions(left + 30, y + 6, PANEL_W - 60, 20).build());
    }

    private Text label(int hz) {
        boolean active = hz == OledConfig.hz;
        return Text.literal((active ? "§a▶ " : "§7") + hz + " Hz");
    }

    private Text oledLabel() {
        return Text.literal("Tryb OLED: " + (OledConfig.oled ? "§aWŁĄCZONY" : "§cWYŁĄCZONY"));
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.renderBackground(ctx, mouseX, mouseY, delta);

        int left = (width - PANEL_W) / 2;
        int top = (height - PANEL_H) / 2;

        ctx.fill(left - 2, top - 2, left + PANEL_W + 2, top + PANEL_H + 2, 0xFF2A2A2A);
        ctx.fill(left, top, left + PANEL_W, top + PANEL_H, 0xF0000000);
        ctx.fill(left, top, left + PANEL_W, top + 32, 0xFF0B0B0B);
        ctx.fill(left, top + 32, left + PANEL_W, top + 34, 0xFF00D4FF);

        ctx.drawCenteredTextWithShadow(textRenderer, "§lOLED MONITOR", width / 2, top + 8, 0xFFFFFFFF);
        ctx.drawCenteredTextWithShadow(textRenderer,
                "Odświeżanie: " + OledConfig.hz + " Hz", width / 2, top + 21, 0xFF00D4FF);
    }
}
