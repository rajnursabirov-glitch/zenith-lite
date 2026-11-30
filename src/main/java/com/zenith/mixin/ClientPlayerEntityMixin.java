package com.zenith.mixin;

import com.zenith.ZenithClient;
import com.zenith.module.impl.KillAura;
import com.zenith.module.impl.NoFall;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        ClientPlayerEntity player = (ClientPlayerEntity)(Object)this;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.interactionManager == null) return;

        KillAura ka = ZenithClient.INSTANCE.moduleManager.get(KillAura.class);
        if (ka != null && ka.isEnabled()) {
            for (Entity e : mc.world.getEntities()) {
                if (e == player || !(e instanceof LivingEntity le)) continue;
                if (le.isDead() || le.getHealth() <= 0) continue;
                if (e instanceof PlayerEntity pe && pe.isCreative()) continue;
                if (player.distanceTo(e) > ka.range) continue;
                mc.interactionManager.attackEntity(player, e);
                player.swingHand(Hand.MAIN_HAND);
                break;
            }
        }

        NoFall nf = ZenithClient.INSTANCE.moduleManager.get(NoFall.class);
        if (nf != null && nf.isEnabled() && player.fallDistance > 2.0f && mc.getNetworkHandler() != null) {
            mc.getNetworkHandler().sendPacket(
                    new PlayerMoveC2SPacket.OnGroundOnly(true, player.horizontalCollision));
        }
    }
}
