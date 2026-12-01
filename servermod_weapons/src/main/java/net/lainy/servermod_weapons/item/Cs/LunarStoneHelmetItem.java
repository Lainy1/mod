package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class LunarStoneHelmetItem extends CsArmorItemRegular {
    public LunarStoneHelmetItem() {
        super(new LunarStoneArmorMaterial(), ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1));
    }
}