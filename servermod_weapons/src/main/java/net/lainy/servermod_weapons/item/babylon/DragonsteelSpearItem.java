package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DragonsteelSpearItem extends GeoBabylonSwordItem {
    public DragonsteelSpearItem() {
        super(Tiers.DIAMOND, 11, -2.4F, new Item.Properties().fireResistant(), "dragonsteel_spear", "animations/weapon_types/spear.animation.json");
    }
}