package net.lainy.servermod_weapons.item.Sins;

import net.lainy.servermod_weapons.item.Cs.CsArmorItemRegular;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class DarksteelHelmetItem extends CsArmorItemRegular {
    public DarksteelHelmetItem() {
        super(new DarksteelArmorMaterial(), ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1));
    }
}