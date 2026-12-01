package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class LunarStoneLeggingsItem extends CsArmorItemRegular {
    public LunarStoneLeggingsItem() {
        super(new LunarStoneArmorMaterial(), ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1));
    }
}