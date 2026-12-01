package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.Item;

public class CsSwordItemRegular extends SwordItem {
    public CsSwordItemRegular(Tiers tier, int attackDamageModifier, float attackSpeedModifier, Item.Properties properties) {
        super(tier, attackDamageModifier, attackSpeedModifier, properties);
    }
}