package icu.aimerny.merin.generator.provider;

import icu.aimerny.merin.Merin;
import icu.aimerny.merin.registry.BlockRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class MerinBlockStateProvider extends BlockStateProvider {
    public MerinBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Merin.MERIN, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockRegister(BlockRegistry.BLOCK_SULFUR.get());
        simpleBlockRegister(BlockRegistry.BLOCK_MY_CONTAINER.get());
    }

    private void simpleBlockRegister(Block block){
        this.simpleBlock(block, cubeAll(block));
        this.simpleBlockItem(block, cubeAll(block));
    }
}
