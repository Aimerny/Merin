package icu.aimerny.merin.registry.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ColdApple extends Item {
    public static final FoodProperties foodProp = new FoodProperties.Builder()
            .alwaysEdible().fast().nutrition(114).saturationModifier(0.5F)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 1000, 5), 1F)
            .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 1000, 3), 1F)
            .effect(() -> new MobEffectInstance(MobEffects.HEAL, 1000, 2), 1F)
            .build();
    public ColdApple() {
        super(new Properties().food(foodProp).rarity(Rarity.EPIC));
    }
}
