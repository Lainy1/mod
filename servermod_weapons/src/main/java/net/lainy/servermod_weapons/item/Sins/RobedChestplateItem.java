package net.lainy.servermod_weapons.item.Sins;

import net.lainy.servermod_weapons.item.Cs.CsArmorItemRegular;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class RobedChestplateItem extends CsArmorItemRegular {
    public RobedChestplateItem() {
        super(new RobedArmorMaterial(), ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1));
    }
}