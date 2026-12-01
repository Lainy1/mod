package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DiamondSickleItem extends GeoBabylonAxeItem {
    public DiamondSickleItem() {
        super(Tiers.DIAMOND, 7, -2.8F, new Item.Properties(), "diamond_sickle", "animations/weapon_types/sickle.animation.json");
    }
}