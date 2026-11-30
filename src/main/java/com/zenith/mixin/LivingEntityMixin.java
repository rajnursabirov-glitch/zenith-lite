package com.zenith.mixin;

import com.zenith.ZenithClient;
import com.zenith.module.impl.Fly;
import com.zenith.module.impl.Speed;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
    private void onTravel(Vec3d movementInput, CallbackInfo ci) {
        if (!((Object)this instanceof ClientPlayerEntity player)) return;
        MinecraftClient mc = MinecraftClient.getInstance();

        Fly fly = ZenithClient.INSTANCE.moduleManager.get(Fly.class);
        if (fly != null && fly.isEnabled()) {
            player.setVelocity(0, 0, 0);
            Vec3d forward = Vec3d.fromPolar(0, player.getYaw()).multiply(fly.speed);
            Vec3d right = Vec3d.fromPolar(0, player.getYaw() + 90).multiply(fly.speed);
            double x = 0, y = 0, z = 0;
            if (mc.options.forwardKey.isPressed()) { x += forward.x; z += forward.z; }
            if (mc.options.backKey.isPressed())    { x -= forward.x; z -= forward.z; }
            if (mc.options.leftKey.isPressed())    { x -= right.x;   z -= right.z; }
            if (mc.options.rightKey.isPressed())   { x += right.x;   z += right.z; }
            if (mc.options.jumpKey.isPressed())    y += fly.speed;
            if (mc.options.sneakKey.isPressed())   y -= fly.speed;
            player.setVelocity(x, y, z);
            player.move(MovementType.SELF, player.getVelocity());
            ci.cancel();
            return;
        }

        Speed speed = ZenithClient.INSTANCE.moduleManager.get(Speed.class);
        if (speed != null && speed.isEnabled()) {
            Vec3d v = player.getVelocity();
            player.setVelocity(v.x * speed.multiplier, v.y, v.z * speed.multiplier);
        }
    }
}
