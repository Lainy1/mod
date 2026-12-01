package net.lainy.servermod_weapons.entity;

import net.lainy.servermod_weapons.ServermodWeapons;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ServermodWeapons.MOD_ID);

    public static final RegistryObject<EntityType<ThrownSpearEntity>> THROWN_SPEAR = ENTITY_TYPES.register("thrown_spear",
        () -> EntityType.Builder.<ThrownSpearEntity>of((entityType, level) -> new ThrownSpearEntity(entityType, level), MobCategory.MISC)
            .sized(0.5f, 0.5f)
            .build("thrown_spear"));

    public static final RegistryObject<EntityType<ThrownSamuraiProjectile>> THROWN_SAMURAI_PROJECTILE = ENTITY_TYPES.register("thrown_samurai_projectile",
        () -> EntityType.Builder.<ThrownSamuraiProjectile>of(ThrownSamuraiProjectile::new, MobCategory.MISC)
            .sized(0.25f, 0.25f)
            .clientTrackingRange(4)
            .updateInterval(10)
            .build("thrown_samurai_projectile"));

    public static void register(net.minecraftforge.eventbus.api.IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
