package net.lainy.servermod_weapons.item.Sins;

import net.lainy.servermod_weapons.item.Cs.CsArmorItemRegular;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class DarksteelLeggingsItem extends CsArmorItemRegular {
    public DarksteelLeggingsItem() {
        super(new DarksteelArmorMaterial(), ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1));
    }
}