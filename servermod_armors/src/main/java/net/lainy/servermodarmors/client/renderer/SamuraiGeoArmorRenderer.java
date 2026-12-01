package net.lainy.servermodarmors.client.renderer;

import net.lainy.servermodarmors.client.model.SamuraiGeoArmorModel;
import net.lainy.servermodarmors.item.SamuraiGeoArmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class SamuraiGeoArmorRenderer extends GeoArmorRenderer<SamuraiGeoArmorItem> {
    public SamuraiGeoArmorRenderer() {
        super(new SamuraiGeoArmorModel());
    }
}
