package icu.aimerny.merin.registry;

import icu.aimerny.merin.Merin;
import icu.aimerny.merin.registry.item.ColdApple;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEM_REG = DeferredRegister.createItems(Merin.MERIN);
    public static final String ID_PAU_INGOT = "pau_ingot";
    public static final String ID_COLD_APPLE = "cold_apple";

    public static final DeferredHolder<Item, Item> PAU_INGOT = ITEM_REG.register(ID_PAU_INGOT,
            () -> new Item(new Item.Properties().fireResistant()
                    .food(new FoodProperties.Builder()
                            .nutrition(1)
                            .alwaysEdible()
                            .saturationModifier(0.5F)
                            .fast()
                            .build())));
    public static final DeferredHolder<Item, ColdApple> COLD_APPLE = ITEM_REG.register(ID_COLD_APPLE, ColdApple::new);

    public static void register(IEventBus bus) {
        ITEM_REG.register(bus);
    }
}
