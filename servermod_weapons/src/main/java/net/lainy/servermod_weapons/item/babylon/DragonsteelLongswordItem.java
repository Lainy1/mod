package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DragonsteelLongswordItem extends GeoBabylonSwordItem {
    public DragonsteelLongswordItem() {
        super(Tiers.DIAMOND, 12, -2.2F, new Item.Properties().fireResistant(), "dragonsteel_longsword", "animations/weapon_types/longsword.animation.json");
    }
}