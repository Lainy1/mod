package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class NetheriteTachiItem extends GeoBabylonSwordItem {
    public NetheriteTachiItem() {
        super(Tiers.NETHERITE, 11, -2.5F, new Item.Properties().fireResistant(), "netherite_tachi", "animations/weapon_types/tachi.animation.json");
    }
}