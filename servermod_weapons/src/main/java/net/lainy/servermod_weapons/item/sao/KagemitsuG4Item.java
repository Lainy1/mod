package net.lainy.servermod_weapons.item.sao;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;
import org.joml.Vector3f;

/**
 * Kagemitsu G4 (Photon Sword) — one-handed photon blade with a fullbright emissive
 * purple plasma model (forge:composite translucent + block_light=15) and subtle
 * violet energy particles while held.
 */
public class KagemitsuG4Item extends SwordItem {
    private static final DustParticleOptions PHOTON_PURPLE_GLOW =
            new DustParticleOptions(new Vector3f(0.76F, 0.22F, 1.0F), 0.55F);

    public KagemitsuG4Item() {
        super(Tiers.NETHERITE, 5, -2.0F, new Item.Properties().rarity(Rarity.RARE).fireResistant());
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);
        if (!level.isClientSide || !(entity instanceof LivingEntity living)) {
            return;
        }
        boolean heldInMain = isSelected && living.getMainHandItem() == stack;
        boolean heldInOff = living.getOffhandItem() == stack;
        if (!heldInMain && !heldInOff) {
            return;
        }
        if ((entity.tickCount & 3) != 0) {
            return;
        }

        float yawRad = living.yBodyRot * Mth.DEG_TO_RAD;
        float sideSign = heldInMain ? 1.0F : -1.0F;
        double rightX = -Mth.cos(yawRad) * 0.38D * sideSign;
        double rightZ = -Mth.sin(yawRad) * 0.38D * sideSign;
        double forwardX = -Mth.sin(yawRad) * (0.45D + level.random.nextDouble() * 0.55D);
        double forwardZ = Mth.cos(yawRad) * (0.45D + level.random.nextDouble() * 0.55D);

        double px = living.getX() + rightX + forwardX + (level.random.nextDouble() - 0.5D) * 0.08D;
        double py = living.getY() + living.getBbHeight() * 0.58D + level.random.nextDouble() * 0.55D;
        double pz = living.getZ() + rightZ + forwardZ + (level.random.nextDouble() - 0.5D) * 0.08D;

        level.addParticle(PHOTON_PURPLE_GLOW, px, py, pz, 0.0D, 0.015D, 0.0D);
    }
}
