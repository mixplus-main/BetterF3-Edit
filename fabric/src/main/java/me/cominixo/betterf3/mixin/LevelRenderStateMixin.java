package me.cominixo.betterf3.mixin;

import me.cominixo.betterf3.BetterF3Fabric;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.LevelRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(LevelRenderState.class)
public class LevelRenderStateMixin {

    @Shadow
    @Final
    public List<EntityRenderState> entityRenderStates;

    @Inject(method = "reset", at = @At(value = "HEAD"))
    private void setCount(CallbackInfo ci) {
        BetterF3Fabric.entityCount = entityRenderStates.size();

    }
}
