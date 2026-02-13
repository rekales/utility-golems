package utility.golems.forge.entity.client;

import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import utility.golems.forge.UtilityGolemsMod;
import utility.golems.forge.entity.ModEntities.MudGolem;

public class MudGolemModel extends GeoModel<MudGolem> {
    /**
     * Returns the resource path for the {@link BakedGeoModel} (model json file) to render based on the provided animatable
     *
     * @param animatable
     */
    @Override
    public ResourceLocation getModelResource(MudGolem animatable) {
        return new ResourceLocation(UtilityGolemsMod.MOD_ID , "geo/entity/mud_golem.geo.json");
    }

    /**
     * Returns the resource path for the texture file to render based on the provided animatable
     *
     * @param animatable
     */
    @Override
    public ResourceLocation getTextureResource(MudGolem animatable) {
        return new ResourceLocation(UtilityGolemsMod.MOD_ID , "textures/entity/mud_golem.png");
    }

    /**
     * Returns the resourcepath for the {@link BakedAnimations} (animation json file) to use for animations based on the provided animatable
     *
     * @param animatable
     */
    @Override
    public ResourceLocation getAnimationResource(MudGolem animatable) {
        return new ResourceLocation(UtilityGolemsMod.MOD_ID , "animations/entity/mud_golem.animation.json");
    }
}
