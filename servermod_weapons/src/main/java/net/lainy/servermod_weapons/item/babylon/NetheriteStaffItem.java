package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class NetheriteStaffItem extends GeoBabylonSwordItem {
    public NetheriteStaffItem() {
        super(Tiers.NETHERITE, 8, -3.0F, new Item.Properties().fireResistant(), "netherite_staff", "animations/weapon_types/staff.animation.json");
    }
}