package net.lainy.servermod_weapons.item.babylon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class NetheriteSickleItem extends GeoBabylonAxeItem {
    public NetheriteSickleItem() {
        super(Tiers.NETHERITE, 9, -2.8F, new Item.Properties().fireResistant(), "netherite_sickle", "animations/weapon_types/sickle.animation.json");
    }
}