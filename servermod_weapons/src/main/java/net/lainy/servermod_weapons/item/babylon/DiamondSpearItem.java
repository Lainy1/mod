package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DiamondSpearItem extends GeoBabylonSwordItem {
    public DiamondSpearItem() {
        super(Tiers.DIAMOND, 7, -2.6F, new Item.Properties(), "diamond_spear", "animations/weapon_types/spear.animation.json");
    }
}