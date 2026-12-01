package net.lainy.servermod_weapons.item.Sins;

import net.lainy.servermod_weapons.item.Cs.CsArmorItemRegular;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class RobedHelmetItem extends CsArmorItemRegular {
    public RobedHelmetItem() {
        super(new RobedArmorMaterial(), ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1));
    }
}