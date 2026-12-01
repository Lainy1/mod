package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class NetheriteClawsItem extends GeoBabylonAxeItem {
    public NetheriteClawsItem() {
        super(Tiers.NETHERITE, 10, -3.0F, new Item.Properties().fireResistant(), "netherite_claws", "animations/weapon_types/claws.animation.json");
    }
}