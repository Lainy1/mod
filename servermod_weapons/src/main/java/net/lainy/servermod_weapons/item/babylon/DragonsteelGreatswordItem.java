package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DragonsteelGreatswordItem extends GeoBabylonSwordItem {
    public DragonsteelGreatswordItem() {
        super(Tiers.DIAMOND, 14, -2.6F, new Item.Properties().fireResistant(), "dragonsteel_greatsword", "animations/weapon_types/greatsword.animation.json");
    }
}