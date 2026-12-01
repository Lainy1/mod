package net.lainy.servermodarmors.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

// Р”РѕР±Р°РІР»СЏРµРј implements ICurioItem РґР»СЏ СЃРѕРІРјРµСЃС‚РёРјРѕСЃС‚Рё СЃРѕ СЃР»РѕС‚Р°РјРё Curios
public class nightItem extends Item implements ICurioItem {
    
    public nightItem(Properties properties) {
        super(properties);
    }

    // РўРІРѕР№ РјРµС‚РѕРґ: СѓРєР°Р·С‹РІР°РµС‚ РёРіСЂРµ, С‡С‚Рѕ РїСЂРµРґРјРµС‚ РјРѕР¶РЅРѕ РЅР°РґРµС‚СЊ РІ СЃС‚Р°РЅРґР°СЂС‚РЅС‹Р№ СЃР»РѕС‚ РіРѕР»РѕРІС‹
    @Override
    public EquipmentSlot getEquipmentSlot(ItemStack stack) {
        return EquipmentSlot.HEAD;
    }

    // 1. РњРµС‚РѕРґ РґР»СЏ СЃР»РѕС‚Р° Curios: РІС‹РґР°РµС‚ РЅРѕС‡РЅРѕРµ Р·СЂРµРЅРёРµ
    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        if (slotContext.entity() instanceof Player player && !player.level().isClientSide()) {
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false, true));
        }
    }

    // 2. РњРµС‚РѕРґ РґР»СЏ СЃС‚Р°РЅРґР°СЂС‚РЅРѕРіРѕ РёРЅРІРµРЅС‚Р°СЂСЏ: РІС‹РґР°РµС‚ Р·СЂРµРЅРёРµ, РµСЃР»Рё РЅР°РґРµС‚Рѕ РІ СЃР»РѕС‚ С€Р»РµРјР°
    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (entity instanceof Player player && !level.isClientSide()) {
            // РџСЂРѕРІРµСЂСЏРµРј, С‡С‚Рѕ РїСЂРµРґРјРµС‚ РЅР°РґРµС‚ РёРјРµРЅРЅРѕ РЅР° РіРѕР»РѕРІСѓ (Р° РЅРµ РїСЂРѕСЃС‚Рѕ Р»РµР¶РёС‚ РІ СЂСЋРєР·Р°РєРµ)
            if (player.getItemBySlot(EquipmentSlot.HEAD) == stack) {
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 300, 0, false, false, true));
            }
        }
    }
}
