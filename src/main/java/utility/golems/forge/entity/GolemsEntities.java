package utility.golems.forge.entity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import utility.golems.forge.entity.ModEntities.MudGolem;

import static utility.golems.forge.UtilityGolemsMod.MOD_ID;

public class GolemsEntities {
    private static final DeferredRegister<EntityType<?>> GOLEMS = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,MOD_ID);
    public static final RegistryObject<EntityType<MudGolem>> MUD_GOLEM = GOLEMS.register("mud_golem", ()-> EntityType.Builder.of(MudGolem::new , MobCategory.CREATURE).sized(1.0f,1.0f).build("mud_golem"));
    public static void register(IEventBus eventBus) {
        GOLEMS.register(eventBus);
    }
}
