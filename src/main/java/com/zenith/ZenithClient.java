package com.zenith;

import com.zenith.module.ModuleManager;
import com.zenith.render.ESPRenderer;
import com.zenith.ui.ClickGuiScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ZenithClient implements ClientModInitializer {
    public static ZenithClient INSTANCE;
    public ModuleManager moduleManager;
    public KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        INSTANCE = this;
        moduleManager = new ModuleManager();
        moduleManager.init();
        ESPRenderer.register();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.zenith.opengui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.zenith"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
            moduleManager.onTick();
        });
    }
}
