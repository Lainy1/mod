package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DiamondDaggerItem extends GeoBabylonSwordItem {
    public DiamondDaggerItem() {
        super(Tiers.DIAMOND, 5, -1.8F, new Item.Properties(), "diamond_dagger", "animations/weapon_types/dagger.animation.json");
    }
}