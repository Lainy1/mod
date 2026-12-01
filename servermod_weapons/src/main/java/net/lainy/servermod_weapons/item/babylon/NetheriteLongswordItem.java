package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class NetheriteLongswordItem extends GeoBabylonSwordItem {
    public NetheriteLongswordItem() {
        super(Tiers.NETHERITE, 10, -2.4F, new Item.Properties().fireResistant(), "netherite_longsword", "animations/weapon_types/longsword.animation.json");
    }
}