package net.lainy.servermod_skills.mixin;

import net.minecraftforge.fml.loading.FMLLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

/**
 * Conditionally enables SmoothPlayerAnimations (spa_packs) integration mixins ONLY when spa_packs is present,
 * ensuring servermod_skills runs cleanly both with and without SmoothPlayerAnimations installed.
 */
public class ServerModSkillsMixinPlugin implements IMixinConfigPlugin {
    private boolean spaLoaded;

    @Override
    public void onLoad(String mixinPackage) {
        this.spaLoaded = detectSpaPacks();
    }

    private boolean detectSpaPacks() {
        try {
            if (FMLLoader.getLoadingModList() != null
                    && FMLLoader.getLoadingModList().getModFileById("spa_packs") != null) {
                return true;
            }
        } catch (Throwable ignored) {
            // Fallback to resource check without prematurely loading target classes
        }
        try {
            ClassLoader cl = ServerModSkillsMixinPlugin.class.getClassLoader();
            return cl != null && cl.getResource("com/huaxiaosheng/spapacks/client/RigPlayerModel.class") != null;
        } catch (Throwable ignored) {
            return false;
        }
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName != null && mixinClassName.endsWith(".SpaRigPlayerModelMixin")) {
            return this.spaLoaded;
        }
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
