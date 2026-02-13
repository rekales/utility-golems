package utility.golems.forge.event;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import utility.golems.forge.UtilityGolemsMod;
import utility.golems.forge.entity.GolemsEntities;
import utility.golems.forge.entity.ModEntities.MudGolem;


public class ModServerFMBusEvents {
    @Mod.EventBusSubscriber(modid = UtilityGolemsMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModEBusEvents {
        @SubscribeEvent
        public static void registerAttributesEvent(EntityAttributeCreationEvent event) {
            event.put(GolemsEntities.MUD_GOLEM.get(), MudGolem.setAttributes());
        }
    }
    @Mod.EventBusSubscriber(modid = UtilityGolemsMod.MOD_ID , bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ForgeEBusEvents {

    }

}
