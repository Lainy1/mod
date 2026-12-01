package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DiamondClawsItem extends GeoBabylonAxeItem {
    public DiamondClawsItem() {
        super(Tiers.DIAMOND, 8, -3.0F, new Item.Properties(), "diamond_claws", "animations/weapon_types/claws.animation.json");
    }
}