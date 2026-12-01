package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DiamondTachiItem extends GeoBabylonSwordItem {
    public DiamondTachiItem() {
        super(Tiers.DIAMOND, 9, -2.5F, new Item.Properties(), "diamond_tachi", "animations/weapon_types/tachi.animation.json");
    }
}