package net.lainy.servermodarmors.client.model;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.item.ArmoredChemicalItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ArmoredChemicalModel extends GeoModel<ArmoredChemicalItem> {
    @Override
    public ResourceLocation getModelResource(ArmoredChemicalItem object) {
        // РЈР±РµРґРёСЃСЊ, С‡С‚Рѕ С„Р°Р№Р» РјРѕРґРµР»Рё РЅР°Р·С‹РІР°РµС‚СЃСЏ РёРјРµРЅРЅРѕ С‚Р°Рє
        return new ResourceLocation(ServermodAddon.MOD_ID, "geo/armored_chemical.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(ArmoredChemicalItem object) {
        // РЈР±РµРґРёСЃСЊ, С‡С‚Рѕ С„Р°Р№Р» С‚РµРєСЃС‚СѓСЂС‹ РЅР°Р·С‹РІР°РµС‚СЃСЏ РёРјРµРЅРЅРѕ С‚Р°Рє
        return new ResourceLocation(ServermodAddon.MOD_ID, "textures/armor/armored_chemical.png");
    }

    @Override
    public ResourceLocation getAnimationResource(ArmoredChemicalItem animatable) {
        // Р•СЃР»Рё РµСЃС‚СЊ Р°РЅРёРјР°С†РёСЏ, СЂР°СЃРєРѕРјРјРµРЅС‚РёСЂСѓР№ СЃС‚СЂРѕРєСѓ РЅРёР¶Рµ Рё СѓРєР°Р¶Рё С„Р°Р№Р». Р•СЃР»Рё РЅРµС‚ вЂ” РѕСЃС‚Р°РІСЊ return null;
        // return new ResourceLocation(ServermodAddon.MOD_ID, "animations/armored_chemical.animation.json");
        return null;
    }
}

