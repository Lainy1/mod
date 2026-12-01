package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DiamondStaffItem extends GeoBabylonSwordItem {
    public DiamondStaffItem() {
        super(Tiers.DIAMOND, 6, -3.0F, new Item.Properties(), "diamond_staff", "animations/weapon_types/staff.animation.json");
    }
}