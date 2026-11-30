package com.zenith.mixin;

import com.zenith.ZenithClient;
import com.zenith.module.impl.XRay;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class BlockMixin {

    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
    private static void onShouldDrawSide(BlockState state, BlockView world, BlockPos pos,
                                         Direction side, BlockPos otherPos,
                                         CallbackInfoReturnable<Boolean> cir) {
        XRay xray = ZenithClient.INSTANCE.moduleManager.get(XRay.class);
        if (xray != null && xray.isEnabled()) {
            cir.setReturnValue(xray.isVisible(state.getBlock()));
        }
    }
}
