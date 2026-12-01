package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DragonsteelSickleItem extends GeoBabylonAxeItem {
    public DragonsteelSickleItem() {
        super(Tiers.DIAMOND, 11, -2.6F, new Item.Properties().fireResistant(), "dragonsteel_sickle", "animations/weapon_types/sickle.animation.json");
    }
}