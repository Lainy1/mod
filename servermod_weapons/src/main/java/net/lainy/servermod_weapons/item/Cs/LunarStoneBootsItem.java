package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class LunarStoneBootsItem extends CsArmorItemRegular {
    public LunarStoneBootsItem() {
        super(new LunarStoneArmorMaterial(), ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1));
    }
}