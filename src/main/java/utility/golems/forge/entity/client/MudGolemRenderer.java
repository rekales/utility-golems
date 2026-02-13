package utility.golems.forge.entity.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import utility.golems.forge.UtilityGolemsMod;
import utility.golems.forge.entity.ModEntities.MudGolem;

public class MudGolemRenderer extends GeoEntityRenderer<MudGolem> {
    /**
     * Creates a new defaulted renderer instance, using the entity's registered id as the file name for its assets
     *
     * @param context
     */
    public MudGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new MudGolemModel());
    }

    @Override
    public ResourceLocation getTextureLocation(MudGolem animatable) {
        return new ResourceLocation(UtilityGolemsMod.MOD_ID , "textures/entity/mud_golem.png");
    }
}
