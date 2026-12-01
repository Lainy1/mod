package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class NetheriteSpearItem extends GeoBabylonSwordItem {
    public NetheriteSpearItem() {
        super(Tiers.NETHERITE, 9, -2.6F, new Item.Properties().fireResistant(), "netherite_spear", "animations/weapon_types/spear.animation.json");
    }
}