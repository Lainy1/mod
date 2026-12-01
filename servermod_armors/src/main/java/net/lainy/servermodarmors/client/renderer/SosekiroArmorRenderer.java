package net.lainy.servermodarmors.client.renderer;

import net.lainy.servermodarmors.client.model.SosekiroArmorModel;
import net.lainy.servermodarmors.item.SosekiroArmorItem;
import net.minecraft.world.entity.EquipmentSlot;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class SosekiroArmorRenderer extends GeoArmorRenderer<SosekiroArmorItem> {
    public SosekiroArmorRenderer() {
        super(new SosekiroArmorModel());
    }

    // Р­С‚РѕС‚ РјРµС‚РѕРґ РїРµСЂРµРѕРїСЂРµРґРµР»СЏРµС‚ СЃС‚Р°РЅРґР°СЂС‚РЅС‹Рµ РїСЂР°РІРёР»Р° РІРёРґРёРјРѕСЃС‚Рё Р±СЂРѕРЅРё
    @Override
    protected void applyBoneVisibilityBySlot(EquipmentSlot currentSlot) {
        super.applyBoneVisibilityBySlot(currentSlot); // РџСЂРёРјРµРЅСЏРµРј СЃС‚Р°РЅРґР°СЂС‚РЅС‹Рµ (С‚РµР»Рѕ Рё СЂСѓРєРё)
        
        // РџСЂРёРЅСѓРґРёС‚РµР»СЊРЅРѕ РґРµР»Р°РµРј РЅРѕРіРё РІРёРґРёРјС‹РјРё, РґР°Р¶Рµ РµСЃР»Рё СЌС‚Рѕ РЅР°РіСЂСѓРґРЅРёРє
        setBoneVisible(this.rightLeg, true);
        setBoneVisible(this.leftLeg, true);
        
        // Р•СЃР»Рё Сѓ С‚РµР±СЏ РІ РјРѕРґРµР»Рё РµСЃС‚СЊ РµС‰Рµ РїР°РїРєРё РґР»СЏ Р±РѕС‚РёРЅРѕРє (РЅР°РїСЂРёРјРµСЂ, bipedRightBoot), 
        // РјРѕР¶РµС€СЊ СЂР°СЃРєРѕРјРјРµРЅС‚РёСЂРѕРІР°С‚СЊ СЃС‚СЂРѕРєРё РЅРёР¶Рµ:
        // setBoneVisible(this.rightBoot, true);
        // setBoneVisible(this.leftBoot, true);
    }
}
