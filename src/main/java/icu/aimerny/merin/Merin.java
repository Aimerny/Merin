package icu.aimerny.merin;
import icu.aimerny.merin.generator.MerinDataGenerator;
import icu.aimerny.merin.net.NetworkHandler;
import icu.aimerny.merin.registry.BlockEntityRegistry;
import icu.aimerny.merin.registry.BlockRegistry;
import icu.aimerny.merin.registry.ItemRegistry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.jetbrains.annotations.NotNull;

@Mod(Merin.MERIN)
public class Merin {

    public static final String MERIN = "merin";

    public Merin(IEventBus eventBus) {

        ItemRegistry.register(eventBus);
        BlockRegistry.register(eventBus);
        MerinDataGenerator.register(eventBus);
        BlockEntityRegistry.register(eventBus);

        eventBus.addListener(Merin::registerPayload);
    }

    public static @NotNull ResourceLocation of(String id) {
        return ResourceLocation.fromNamespaceAndPath(MERIN, id);
    }

    public static void registerPayload(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(NetworkHandler.PROTOCOL_VERSION);
        NetworkHandler.init(registrar);
    }
}
