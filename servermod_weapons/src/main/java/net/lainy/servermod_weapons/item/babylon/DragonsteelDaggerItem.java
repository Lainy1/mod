package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DragonsteelDaggerItem extends GeoBabylonSwordItem {
    public DragonsteelDaggerItem() {
        super(Tiers.DIAMOND, 9, -1.6F, new Item.Properties().fireResistant(), "dragonsteel_dagger", "animations/weapon_types/dagger.animation.json");
    }
}