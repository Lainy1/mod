package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class LunarStoneChestplateItem extends CsArmorItemRegular {
    public LunarStoneChestplateItem() {
        super(new LunarStoneArmorMaterial(), ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1));
    }
}