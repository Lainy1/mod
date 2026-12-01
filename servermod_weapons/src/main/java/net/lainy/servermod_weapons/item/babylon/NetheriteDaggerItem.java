package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class NetheriteDaggerItem extends GeoBabylonSwordItem {
    public NetheriteDaggerItem() {
        super(Tiers.NETHERITE, 7, -1.8F, new Item.Properties().fireResistant(), "netherite_dagger", "animations/weapon_types/dagger.animation.json");
    }
}