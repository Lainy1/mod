package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class DragonsteelStaffItem extends GeoBabylonSwordItem {
    public DragonsteelStaffItem() {
        super(Tiers.DIAMOND, 10, -2.8F, new Item.Properties().fireResistant(), "dragonsteel_staff", "animations/weapon_types/staff.animation.json");
    }
}