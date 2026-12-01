package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DiamondGreatswordItem extends GeoBabylonSwordItem {
    public DiamondGreatswordItem() {
        super(Tiers.DIAMOND, 10, -2.8F, new Item.Properties(), "diamond_greatsword", "animations/weapon_types/greatsword.animation.json");
    }
}