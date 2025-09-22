package icu.aimerny.merin.registry;

import com.mojang.datafixers.DSL;
import icu.aimerny.merin.Merin;
import icu.aimerny.merin.registry.entity.MyContainerEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockEntityRegistry {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Merin.MERIN);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MyContainerEntity>> MY_CONTAINER_ENTITY = BLOCK_ENTITIES.register(
            BlockRegistry.ID_MY_CONTAINER,
            () -> BlockEntityType.Builder.of(MyContainerEntity::new, BlockRegistry.BLOCK_MY_CONTAINER.get())
                    .build(DSL.remainderType()));

    public static void register(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
    }
}
