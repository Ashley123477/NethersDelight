package umpaz.nethersdelight.common.utility;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class NDFoods
{
	
	public static final FoodProperties HOGLIN_LOIN = (new FoodProperties.Builder())
			.nutrition(3).saturationModifier(0.25f)
			.build();
	
	public static final FoodProperties HOGLIN_SIRLOIN = (new FoodProperties.Builder())
			.nutrition(7).saturationModifier(0.75f).build();
	
	public static final FoodProperties STRIDER_SLICE = (new FoodProperties.Builder())
			.nutrition(4).saturationModifier(0.7f)
			.effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 400, 0), 1.0F)
			.build();
	
	public static final FoodProperties GRILLED_STRIDER = (new FoodProperties.Builder())
			.nutrition(10).saturationModifier(0.9f)
			.effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0), 1.0F)
			.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 2400, 0), 1.0F)
			.build();
	
	public static final FoodProperties WARPED_MOLDY_MEAT = (new FoodProperties.Builder())
			.nutrition(9).saturationModifier(0.8f)
			.effect(() -> new MobEffectInstance(MobEffects.BLINDNESS, 200, 0), 1.0F)
			.effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200, 0), 1.0F)
			.build();
	
	public static final FoodProperties GROUND_STRIDER = (new FoodProperties.Builder())
			.nutrition(2).saturationModifier(0.75f)
			.effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 200, 0), 1.0F)
			.effect(() -> new MobEffectInstance(MobEffects.POISON, 200, 0), 0.35F)
			.build();
	
	public static final FoodProperties STRIDER_MOSS_STEW = (new FoodProperties.Builder())
			.nutrition(8).saturationModifier(0.6f)
			.effect(() -> new MobEffectInstance(ModEffects.COMFORT, 2400, 0), 1.0F)
			.build();
	
	public static final FoodProperties HOGLIN_EAR = (new FoodProperties.Builder())
			.nutrition(2).saturationModifier(0.5f)
			.fast().build();
	
	public static final FoodProperties PLATE_OF_STUFFED_HOGLIN_SNOUT = (new FoodProperties.Builder())
			.nutrition(14).saturationModifier(0.9f)
			.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 4800, 0), 1.0F)
			.build();
	
	public static final FoodProperties PLATE_OF_STUFFED_HOGLIN_HAM = (new FoodProperties.Builder())
			.nutrition(10).saturationModifier(0.75f)
			.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 2400, 0), 1.0F)
			.build();
	
	public static final FoodProperties PLATE_OF_STUFFED_HOGLIN_ROAST = (new FoodProperties.Builder())
			.nutrition(8).saturationModifier(0.6f)
			.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 2400, 0), 1.0F)
			.build();
	
	public static final FoodProperties PROPELPEARL = (new FoodProperties.Builder())
			.nutrition(2).saturationModifier(0.5f)
			.build();
	
	public static final FoodProperties NETHER_SKEWER = (new FoodProperties.Builder())
			.nutrition(7).saturationModifier(0.5f)
			.build();
	
	public static final FoodProperties MAGMA_GELATIN = (new FoodProperties.Builder())
			.nutrition(1).saturationModifier(6.0f)
			.effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1.0F)
			.build();
}
