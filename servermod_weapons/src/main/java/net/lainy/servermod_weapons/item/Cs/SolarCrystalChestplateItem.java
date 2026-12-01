package net.lainy.servermod_weapons.item.Cs;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class SolarCrystalChestplateItem extends CsArmorItemRegular {
    public SolarCrystalChestplateItem() {
        super(new SolarCrystalArmorMaterial(), ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1));
    }
}