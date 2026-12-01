package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class SolarCrystalLeggingsItem extends CsArmorItemRegular {
    public SolarCrystalLeggingsItem() {
        super(new SolarCrystalArmorMaterial(), ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1));
    }
}