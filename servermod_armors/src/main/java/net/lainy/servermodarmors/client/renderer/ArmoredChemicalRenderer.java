package net.lainy.servermodarmors.client.renderer;

import net.lainy.servermodarmors.client.model.ArmoredChemicalModel;
import net.lainy.servermodarmors.item.ArmoredChemicalItem;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class ArmoredChemicalRenderer extends GeoArmorRenderer<ArmoredChemicalItem> {
    public ArmoredChemicalRenderer() {
        super(new ArmoredChemicalModel());
    }
}
