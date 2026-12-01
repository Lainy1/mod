package net.lainy.servermod_weapons.item.Sins;

import net.lainy.servermod_weapons.item.Cs.CsArmorItemRegular;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class DarksteelChestplateItem extends CsArmorItemRegular {
    public DarksteelChestplateItem() {
        super(new DarksteelArmorMaterial(), ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1));
    }
}