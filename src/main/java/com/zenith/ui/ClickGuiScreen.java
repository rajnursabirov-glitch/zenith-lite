package com.zenith.ui;

import com.zenith.ZenithClient;
import com.zenith.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class ClickGuiScreen extends Screen {
    private final List<Module> displayed = new ArrayList<>();

    public ClickGuiScreen() { super(Text.literal("Zenith Lite")); }

    @Override
    protected void init() {
        displayed.clear();
        displayed.addAll(ZenithClient.INSTANCE.moduleManager.getModules());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0x88000000);
        int x = 20, y = 20;
        for (Module m : displayed) {
            String label = (m.isEnabled() ? "[ON]  " : "[OFF] ") + m.getName();
            int color = m.isEnabled() ? 0xFF00FF00 : 0xFFFF5555;
            ctx.drawText(textRenderer, label, x, y, color, true);
            y += 12;
        }
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = 20, y = 20;
        for (Module m : displayed) {
            if (mouseX >= x && mouseX <= x + 150 && mouseY >= y && mouseY <= y + 12) {
                m.toggle();
                return true;
            }
            y += 12;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
