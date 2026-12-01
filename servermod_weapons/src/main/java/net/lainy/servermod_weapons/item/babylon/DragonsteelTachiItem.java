package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DragonsteelTachiItem extends GeoBabylonSwordItem {
    public DragonsteelTachiItem() {
        super(Tiers.DIAMOND, 13, -2.3F, new Item.Properties().fireResistant(), "dragonsteel_tachi", "animations/weapon_types/tachi.animation.json");
    }
}