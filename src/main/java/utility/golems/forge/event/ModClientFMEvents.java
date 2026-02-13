package utility.golems.forge.event;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import utility.golems.forge.UtilityGolemsMod;
import utility.golems.forge.entity.GolemsEntities;
import utility.golems.forge.entity.ModEntities.MudGolem;
import utility.golems.forge.entity.client.MudGolemRenderer;

public class ModClientFMEvents {
    @Mod.EventBusSubscriber(modid = UtilityGolemsMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ModEBusEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(GolemsEntities.MUD_GOLEM.get() , MudGolemRenderer::new);
        }
    }
}
