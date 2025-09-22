package icu.aimerny.merin.registry;

import icu.aimerny.merin.Merin;
import icu.aimerny.merin.registry.block.MyContainer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockRegistry {

    public static final DeferredRegister<Block> BLOCK_REG = DeferredRegister.createBlocks(Merin.MERIN);
    public static final DeferredRegister<Item> BLOCK_ITEM_REG = DeferredRegister.createItems(Merin.MERIN);

    public static final String ID_SULFUR_BLOCK = "sulfur_block";
    public static final String ID_MY_CONTAINER = "my_container";

    public static final DeferredHolder<Block, Block> BLOCK_SULFUR = BLOCK_REG.register(ID_SULFUR_BLOCK,
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(2.0F, 1.0F).requiresCorrectToolForDrops()));

    public static final DeferredHolder<Item, BlockItem> ITEM_SULFUR_BLOCK = BLOCK_ITEM_REG.register(ID_SULFUR_BLOCK,
            () -> new BlockItem(BLOCK_SULFUR.get(), new Item.Properties()));

    public static final DeferredHolder<Block, Block> BLOCK_MY_CONTAINER = BLOCK_REG.register(ID_MY_CONTAINER,
            () -> new MyContainer(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(2.0F, 1.0F).requiresCorrectToolForDrops()));

    public static final DeferredHolder<Item, BlockItem> ITEM_MY_CONTAINER = BLOCK_ITEM_REG.register(ID_MY_CONTAINER,
            () -> new BlockItem(BLOCK_MY_CONTAINER.get(), new Item.Properties()));

    public static void register(IEventBus bus) {
        BLOCK_REG.register(bus);
        BLOCK_ITEM_REG.register(bus);
    }

}
