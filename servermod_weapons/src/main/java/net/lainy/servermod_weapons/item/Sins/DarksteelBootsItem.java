package net.lainy.servermod_weapons.item.Sins;

import net.lainy.servermod_weapons.item.Cs.CsArmorItemRegular;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class DarksteelBootsItem extends CsArmorItemRegular {
    public DarksteelBootsItem() {
        super(new DarksteelArmorMaterial(), ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1));
    }
}