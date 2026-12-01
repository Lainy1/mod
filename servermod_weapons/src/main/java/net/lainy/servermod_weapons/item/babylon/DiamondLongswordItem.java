package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DiamondLongswordItem extends GeoBabylonSwordItem {
    public DiamondLongswordItem() {
        super(Tiers.DIAMOND, 8, -2.4F, new Item.Properties(), "diamond_longsword", "animations/weapon_types/longsword.animation.json");
    }
}