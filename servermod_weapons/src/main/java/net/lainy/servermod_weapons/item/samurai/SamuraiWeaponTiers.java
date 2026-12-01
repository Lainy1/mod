package net.lainy.servermod_weapons.item.samurai;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public final class SamuraiWeaponTiers {
    public static final Tier STEEL = new ForgeTier(
            3, 1561, 12.0F, 5.0F, 12,
            BlockTags.NEEDS_DIAMOND_TOOL,
            () -> Ingredient.of(Items.IRON_INGOT));

    public static final Tier NETHERITE_SAMURAI = new ForgeTier(
            4, 2561, 12.0F, 5.0F, 25,
            BlockTags.NEEDS_DIAMOND_TOOL,
            () -> Ingredient.of(Items.NETHERITE_INGOT));

    private SamuraiWeaponTiers() {
    }
}
