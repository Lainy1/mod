package net.lainy.servermodarmors.client.model;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.item.UniversalArmorItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class UniversalArmorModel extends GeoModel<UniversalArmorItem> {
    
    @Override
    public ResourceLocation getModelResource(UniversalArmorItem object) {
        // Р”РѕР±Р°РІР»СЏРµРј Рє Р±Р°Р·РѕРІРѕРјСѓ РЅР°Р·РІР°РЅРёСЋ РїСЂРёРїРёСЃРєСѓ (РЅР°РїСЂРёРјРµСЂ, "_boots")
        String piece = getPieceSuffix(object);
        return new ResourceLocation(ServermodAddon.MOD_ID, "geo/" + object.getArmorId() + piece + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(UniversalArmorItem object) {
        String piece = getPieceSuffix(object);
        
        // Р’РќРРњРђРќРР•: Р•СЃР»Рё С‚РІРѕРё РєР°СЂС‚РёРЅРєРё С‚РµРєСЃС‚СѓСЂ С‚РѕР¶Рµ СЂР°Р·РґРµР»РµРЅС‹ (РЅР°РїСЂРёРјРµСЂ, diamond_mage_boots.png), 
        // РѕСЃС‚Р°РІСЊ СЌС‚Сѓ СЃС‚СЂРѕС‡РєСѓ РєР°Рє РµСЃС‚СЊ:
        return new ResourceLocation(ServermodAddon.MOD_ID, "textures/armor/" + object.getArmorId() + piece + ".png");
        
        // Р•РЎР›Р Р–Р• Сѓ С‚РµР±СЏ РћР”РќРђ РѕР±С‰Р°СЏ С‚РµРєСЃС‚СѓСЂР° РЅР° РІРµСЃСЊ СЃРµС‚ (diamond_mage.png), 
        // СѓРґР°Р»Рё СЃС‚СЂРѕС‡РєСѓ РІС‹С€Рµ Рё СЂР°СЃРєРѕРјРјРµРЅС‚РёСЂСѓР№ РЅРёР¶РЅСЋСЋ:
        // return new ResourceLocation(ServermodAddon.MOD_ID, "textures/armor/" + object.getArmorId() + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(UniversalArmorItem animatable) {
        return null;
    }

    // РњРµС‚РѕРґ, РєРѕС‚РѕСЂС‹Р№ Р°РІС‚РѕРјР°С‚РёС‡РµСЃРєРё РїРѕРЅРёРјР°РµС‚, РєР°РєРѕР№ РїСЂРµРґРјРµС‚ СЃРµР№С‡Р°СЃ РЅР°РґРµС‚
    private String getPieceSuffix(UniversalArmorItem item) {
        switch (item.getType()) {
            case HELMET: return "_helmet";
            case CHESTPLATE: return "_chestplate";
            case LEGGINGS: return "_leggings";
            case BOOTS: return "_boots";
            default: return "";
        }
    }
}

