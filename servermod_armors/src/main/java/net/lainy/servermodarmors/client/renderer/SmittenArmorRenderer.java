package net.lainy.servermodarmors.client.renderer;

import net.lainy.servermodarmors.client.model.SmittenArmorModel;
import net.lainy.servermodarmors.item.SmittenArmorItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class SmittenArmorRenderer extends GeoArmorRenderer<SmittenArmorItem> {
    public SmittenArmorRenderer() {
        super(new SmittenArmorModel());
    }
}
