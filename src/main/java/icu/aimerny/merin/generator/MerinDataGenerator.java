package icu.aimerny.merin.generator;

import icu.aimerny.merin.generator.provider.MerinBlockStateProvider;
import icu.aimerny.merin.generator.provider.MerinItemModelProvider;
import icu.aimerny.merin.generator.provider.lang.ChineseProvider;
import icu.aimerny.merin.generator.provider.lang.EnglishProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class MerinDataGenerator {

    public static void register(IEventBus bus) {
        bus.addListener(MerinDataGenerator::gatherData);
    }


    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();

        // 注册provider
        generator.addProvider(event.includeClient(), new MerinItemModelProvider(packOutput, helper));
        generator.addProvider(event.includeClient(), new MerinBlockStateProvider(packOutput, helper));

        // 语言provider
        generator.addProvider(event.includeClient(), new ChineseProvider(packOutput));
        generator.addProvider(event.includeClient(), new EnglishProvider(packOutput));
    }

}
