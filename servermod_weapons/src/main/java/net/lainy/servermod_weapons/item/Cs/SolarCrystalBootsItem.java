package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class SolarCrystalBootsItem extends CsArmorItemRegular {
    public SolarCrystalBootsItem() {
        super(new SolarCrystalArmorMaterial(), ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1));
    }
}