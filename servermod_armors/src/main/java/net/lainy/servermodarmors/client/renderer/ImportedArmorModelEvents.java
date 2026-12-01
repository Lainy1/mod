package net.lainy.servermodarmors.client.renderer;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.client.model.BascinetHelmetModel;
import net.lainy.servermodarmors.client.model.CoifArmorModel;
import net.lainy.servermodarmors.client.model.ColossusArmorModel;
import net.lainy.servermodarmors.client.model.DoctorArmorModel;
import net.lainy.servermodarmors.client.model.DoteArmorModel;
import net.lainy.servermodarmors.client.model.GothicArmorModel;
import net.lainy.servermodarmors.client.model.KingArmorModel;
import net.lainy.servermodarmors.client.model.KnightArmorModel;
import net.lainy.servermodarmors.client.model.MilanArmorModel;
import net.lainy.servermodarmors.client.model.MilanBootsArmorModel;
import net.lainy.servermodarmors.client.model.RusArmorModel;
import net.lainy.servermodarmors.client.model.ShishakHelmetModel;
import net.lainy.servermodarmors.client.model.SpangenhelmModel;
import net.lainy.servermodarmors.client.model.StegankaArmorModel;
import net.lainy.servermodarmors.client.model.StrangerArmorModel;
import net.lainy.servermodarmors.client.model.TevtonArmorModel;
import net.lainy.servermodarmors.client.model.TwilightMarksmanArmorModel;
import net.lainy.servermodarmors.client.model.TwilightMarksmanHelmetModel;
import net.lainy.servermodarmors.client.model.UshkuinikArmorModel;
import net.mcreator.relda.client.model.ModelDwarfgear;
import net.mcreator.relda.client.model.ModelRougegear;
import net.mcreator.relda.client.model.ModelWolf_hide_set;
import net.mcreator.relda.client.model.Modelcrusader_gear;
import net.mcreator.relda.client.model.Modelelitegear;
import net.mcreator.relda.client.model.Modelgambeson;
import net.mcreator.relda.client.model.Modelgandalfgear;
import net.mcreator.relda.client.model.Modelhood;
import net.mcreator.relda.client.model.Modelhoundarmor;
import net.mcreator.relda.client.model.Modelnorman_gear;
import net.mcreator.relda.client.model.Modelorcarmor1;
import net.mcreator.relda.client.model.Modelorcisharmor3;
import net.mcreator.relda.client.model.Modelplatearmor;
import net.mcreator.relda.client.model.Modelplatearmor2;
import net.mcreator.relda.client.model.Modelwizardgear1;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ServermodAddon.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ImportedArmorModelEvents {
    private ImportedArmorModelEvents() {
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(DoteArmorModel.LAYER_LOCATION, DoteArmorModel::createBodyLayer);
        event.registerLayerDefinition(KnightArmorModel.LAYER_LOCATION, KnightArmorModel::createBodyLayer);
        event.registerLayerDefinition(ColossusArmorModel.LAYER_LOCATION, ColossusArmorModel::createBodyLayer);
        event.registerLayerDefinition(KingArmorModel.LAYER_LOCATION, KingArmorModel::createBodyLayer);
        event.registerLayerDefinition(DoctorArmorModel.LAYER_LOCATION, DoctorArmorModel::createBodyLayer);
        event.registerLayerDefinition(StrangerArmorModel.LAYER_LOCATION, StrangerArmorModel::createBodyLayer);
        event.registerLayerDefinition(TwilightMarksmanArmorModel.LAYER_LOCATION, TwilightMarksmanArmorModel::createBodyLayer);
        event.registerLayerDefinition(TwilightMarksmanHelmetModel.LAYER_LOCATION, TwilightMarksmanHelmetModel::createBodyLayer);
        event.registerLayerDefinition(CoifArmorModel.LAYER_LOCATION, CoifArmorModel::createBodyLayer);
        event.registerLayerDefinition(GothicArmorModel.LAYER_LOCATION, GothicArmorModel::createBodyLayer);
        event.registerLayerDefinition(MilanBootsArmorModel.LAYER_LOCATION, MilanBootsArmorModel::createBodyLayer);
        event.registerLayerDefinition(BascinetHelmetModel.LAYER_LOCATION, BascinetHelmetModel::createBodyLayer);
        event.registerLayerDefinition(MilanArmorModel.LAYER_LOCATION, MilanArmorModel::createBodyLayer);
        event.registerLayerDefinition(RusArmorModel.LAYER_LOCATION, RusArmorModel::createBodyLayer);
        event.registerLayerDefinition(ShishakHelmetModel.LAYER_LOCATION, ShishakHelmetModel::createBodyLayer);
        event.registerLayerDefinition(StegankaArmorModel.LAYER_LOCATION, StegankaArmorModel::createBodyLayer);
        event.registerLayerDefinition(TevtonArmorModel.LAYER_LOCATION, TevtonArmorModel::createBodyLayer);
        event.registerLayerDefinition(UshkuinikArmorModel.LAYER_LOCATION, UshkuinikArmorModel::createBodyLayer);
        event.registerLayerDefinition(SpangenhelmModel.LAYER_LOCATION, SpangenhelmModel::createBodyLayer);

        event.registerLayerDefinition(ModelDwarfgear.LAYER_LOCATION, ModelDwarfgear::createBodyLayer);
        event.registerLayerDefinition(Modelplatearmor.LAYER_LOCATION, Modelplatearmor::createBodyLayer);
        event.registerLayerDefinition(Modelplatearmor2.LAYER_LOCATION, Modelplatearmor2::createBodyLayer);
        event.registerLayerDefinition(Modelcrusader_gear.LAYER_LOCATION, Modelcrusader_gear::createBodyLayer);
        event.registerLayerDefinition(ModelWolf_hide_set.LAYER_LOCATION, ModelWolf_hide_set::createBodyLayer);
        event.registerLayerDefinition(Modelgambeson.LAYER_LOCATION, Modelgambeson::createBodyLayer);
        event.registerLayerDefinition(Modelwizardgear1.LAYER_LOCATION, Modelwizardgear1::createBodyLayer);
        event.registerLayerDefinition(ModelRougegear.LAYER_LOCATION, ModelRougegear::createBodyLayer);
        event.registerLayerDefinition(Modelhood.LAYER_LOCATION, Modelhood::createBodyLayer);
        event.registerLayerDefinition(Modelnorman_gear.LAYER_LOCATION, Modelnorman_gear::createBodyLayer);
        event.registerLayerDefinition(Modelgandalfgear.LAYER_LOCATION, Modelgandalfgear::createBodyLayer);
        event.registerLayerDefinition(Modelorcarmor1.LAYER_LOCATION, Modelorcarmor1::createBodyLayer);
        event.registerLayerDefinition(Modelorcisharmor3.LAYER_LOCATION, Modelorcisharmor3::createBodyLayer);
        event.registerLayerDefinition(Modelhoundarmor.LAYER_LOCATION, Modelhoundarmor::createBodyLayer);
        event.registerLayerDefinition(Modelelitegear.LAYER_LOCATION, Modelelitegear::createBodyLayer);
    }
}
