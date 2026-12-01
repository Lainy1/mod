package net.lainy.servermod_weapons.item.Sins;

import net.lainy.servermod_weapons.item.Cs.CsArmorItemRegular;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class RobedLeggingsItem extends CsArmorItemRegular {
    public RobedLeggingsItem() {
        super(new RobedArmorMaterial(), ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1));
    }
}