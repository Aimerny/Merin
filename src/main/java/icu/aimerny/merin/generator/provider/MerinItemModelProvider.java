package icu.aimerny.merin.generator.provider;

import icu.aimerny.merin.Merin;
import icu.aimerny.merin.registry.ItemRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class MerinItemModelProvider extends ItemModelProvider {
    public MerinItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Merin.MERIN, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        this.singleTexture(ItemRegistry.ID_PAU_INGOT,
                ResourceLocation.withDefaultNamespace("item/generated"),
                "layer0",
                Merin.of("item/"+ItemRegistry.ID_PAU_INGOT));

        this.singleTexture(ItemRegistry.ID_COLD_APPLE,
                ResourceLocation.withDefaultNamespace("item/generated"),
                "layer0",
                Merin.of("item/" + ItemRegistry.ID_COLD_APPLE));
    }
}
