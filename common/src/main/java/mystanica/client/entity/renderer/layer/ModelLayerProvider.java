package mystanica.client.entity.renderer.layer;

import net.minecraft.client.model.geom.builders.LayerDefinition;

@FunctionalInterface
public interface ModelLayerProvider {
    LayerDefinition create();
}