package net.lainy.servermodarmors.item;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class Custom3DHatItem extends Item {
    public Custom3DHatItem(Properties properties) {
        super(properties);
    }

    // Р­С‚РѕС‚ РјРµС‚РѕРґ СѓРєР°Р·С‹РІР°РµС‚ РёРіСЂРµ, С‡С‚Рѕ РїСЂРµРґРјРµС‚ РЅР°РґРµРІР°РµС‚СЃСЏ РЅР° РіРѕР»РѕРІСѓ
    @Override
    public EquipmentSlot getEquipmentSlot(ItemStack stack) {
        return EquipmentSlot.HEAD;
    }
}
