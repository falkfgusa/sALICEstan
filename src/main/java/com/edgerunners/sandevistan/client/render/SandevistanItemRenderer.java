package com.edgerunners.sandevistan.client.render;

import com.edgerunners.sandevistan.item.SandevistanItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class SandevistanItemRenderer extends GeoItemRenderer<SandevistanItem> {

    public SandevistanItemRenderer() {
        super(new SandevistanModel());
    }
}
