package icu.aimerny.merin.generator.provider.lang;

import icu.aimerny.merin.Merin;
import icu.aimerny.merin.registry.BlockRegistry;
import icu.aimerny.merin.registry.ItemRegistry;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ChineseProvider extends LanguageProvider{

    public ChineseProvider(PackOutput output) {
        super(output, Merin.MERIN, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        this.add(ItemRegistry.PAU_INGOT.get(), "PAU锭");
        this.add(ItemRegistry.COLD_APPLE.get(), "深寒苹果");
        this.add(BlockRegistry.BLOCK_SULFUR.get(), "硫磺块");
        this.add(BlockRegistry.BLOCK_MY_CONTAINER.get(), "我的容器");

        this.add("chat.merin.welcome", "欢迎使用Merin!");
    }
}
