package net.lainy.servermod_skills.mixin;

import net.lainy.servermod_skills.client.anim.SpaExternalBridge;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Hooks SmoothPlayerAnimations' RigPlayerModel.capture(AbstractClientPlayer) so SPA blends
 * SAO Sword Skills and all 9 class-specific Weapon Stances (including elbow/knee bends)
 * directly onto its jointed player rig.
 *
 * Annotated with @Pseudo so Mixin AP compiles cleanly without spa_packs on the compile classpath,
 * and conditionally applied via ServerModSkillsMixinPlugin only when spa_packs is installed.
 */
@Pseudo
@Mixin(targets = "com.huaxiaosheng.spapacks.client.RigPlayerModel", remap = false)
public abstract class SpaRigPlayerModelMixin {

    @Inject(method = "capture", at = @At("RETURN"), remap = false, require = 0)
    private void servermod_skills$feedSaoExternalPose(
            AbstractClientPlayer player,
            CallbackInfoReturnable<Object> cir
    ) {
        if (cir != null && cir.getReturnValue() != null) {
            SpaExternalBridge.applyToExternalPose((HumanoidModel<?>) (Object) this, player, cir.getReturnValue());
        }
    }
}
