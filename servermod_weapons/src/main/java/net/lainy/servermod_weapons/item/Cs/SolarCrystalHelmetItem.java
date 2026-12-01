package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class SolarCrystalHelmetItem extends CsArmorItemRegular {
    public SolarCrystalHelmetItem() {
        super(new SolarCrystalArmorMaterial(), ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1));
    }
}