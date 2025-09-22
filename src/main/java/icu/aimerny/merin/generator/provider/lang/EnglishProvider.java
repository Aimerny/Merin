package icu.aimerny.merin.generator.provider.lang;

import icu.aimerny.merin.Merin;
import icu.aimerny.merin.registry.BlockRegistry;
import icu.aimerny.merin.registry.ItemRegistry;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class EnglishProvider extends LanguageProvider{

    public EnglishProvider(PackOutput output) {
        super(output, Merin.MERIN, "en_us");
    }

    @Override
    protected void addTranslations() {
        this.add(ItemRegistry.PAU_INGOT.get(), "PAU Ingot");
        this.add(ItemRegistry.COLD_APPLE.get(), "COLD Apple");
        this.add(BlockRegistry.BLOCK_SULFUR.get(), "Sulfur Block");
        this.add(BlockRegistry.BLOCK_MY_CONTAINER.get(), "My Container");

        this.add("chat.merin.welcome", "Welcome to Merin!");
    }
}
