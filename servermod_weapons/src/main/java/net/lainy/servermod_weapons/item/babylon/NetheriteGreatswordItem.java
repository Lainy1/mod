package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class NetheriteGreatswordItem extends GeoBabylonSwordItem {
    public NetheriteGreatswordItem() {
        super(Tiers.NETHERITE, 12, -2.8F, new Item.Properties().fireResistant(), "netherite_greatsword", "animations/weapon_types/greatsword.animation.json");
    }
}