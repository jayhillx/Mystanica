package com.mystanica.client.renderer;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.util.Pair;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.ListModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.ChestBoat;

import javax.annotation.Nonnull;
import java.util.Map;
import java.util.stream.Stream;

public class MystBoatRenderer extends BoatRenderer {
    private final Map<Boat.Type, Pair<ResourceLocation, ListModel<Boat>>> boatResources;

    public MystBoatRenderer(EntityRendererProvider.Context context, String modId, boolean hasChest) {
        super(context, false);
        this.boatResources = Stream.of(Boat.Type.values()).collect(ImmutableMap.toImmutableMap((key) -> key, (model) -> Pair.of(new ResourceLocation(modId, getTextureLocation(model, hasChest)), createBoatModel(context, model, modId, hasChest))));
    }

    @Nonnull
    @Override
    public Pair<ResourceLocation, ListModel<net.minecraft.world.entity.vehicle.Boat>> getModelWithLocation(@Nonnull net.minecraft.world.entity.vehicle.Boat boat) {
        if (boat instanceof ChestBoat chestBoat) {
            return this.boatResources.get(chestBoat.getVariant());
        } else {
            return this.boatResources.get(boat.getVariant());
        }
    }

    private static String getTextureLocation(Boat.Type type, boolean hasChest) {
        return hasChest ? "textures/entity/boats/chest/" + type.getName() + ".png" : "textures/entity/boats/" + type.getName() + ".png";
    }

    private static ModelLayerLocation createLocation(String modId, String path) {
        return new ModelLayerLocation(new ResourceLocation(modId, path), "main");
    }

    private BoatModel createBoatModel(EntityRendererProvider.Context context, Boat.Type type, String modId, boolean hasChest) {
        ModelLayerLocation location = hasChest ? createLocation(modId, "boats/chest/" + type.getName()) : createLocation(modId, "boats/" + type.getName());
        ModelPart baked = context.bakeLayer(location);
        return hasChest ? new ChestBoatModel(baked) : new BoatModel(baked);
    }

}