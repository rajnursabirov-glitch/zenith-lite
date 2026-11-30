package com.zenith.render;

import com.zenith.ZenithClient;
import com.zenith.module.impl.ESP;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class ESPRenderer {
    public static void register() {
        WorldRenderEvents.LAST.register(context -> {
            ESP esp = ZenithClient.INSTANCE.moduleManager.get(ESP.class);
            if (esp == null || !esp.isEnabled()) return;

            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.world == null || mc.player == null) return;

            Vec3d cam = context.camera().getPos();
            VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
            VertexConsumer lines = provider.getBuffer(RenderLayer.getLines());
            Matrix4f mat = context.matrixStack().peek().getPositionMatrix();

            for (Entity e : mc.world.getEntities()) {
                if (!(e instanceof LivingEntity le) || e == mc.player) continue;
                Box box = le.getBoundingBox().offset(-cam.x, -cam.y, -cam.z);
                WorldRenderer.drawBox(context.matrixStack(), lines, box, 1f, 0f, 0f, 1f);
            }
            provider.draw();
        });
    }
}
