package com.zenith.module.impl;

import com.zenith.module.Category;
import com.zenith.module.Module;
import net.minecraft.client.MinecraftClient;

public class Fullbright extends Module {
    private double oldGamma = 1.0;
    public Fullbright() { super("Fullbright", Category.RENDER); }

    @Override
    public void onEnable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null) oldGamma = mc.options.getGamma().getValue();
    }

    @Override
    public void onDisable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null) mc.options.getGamma().setValue(oldGamma);
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null) mc.options.getGamma().setValue(100.0);
    }
}
