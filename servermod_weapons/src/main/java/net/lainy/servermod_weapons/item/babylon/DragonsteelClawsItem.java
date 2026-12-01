package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DragonsteelClawsItem extends GeoBabylonAxeItem {
    public DragonsteelClawsItem() {
        super(Tiers.DIAMOND, 12, -2.8F, new Item.Properties().fireResistant(), "dragonsteel_claws", "animations/weapon_types/claws.animation.json");
    }
}