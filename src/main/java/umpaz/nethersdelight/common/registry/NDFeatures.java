package umpaz.nethersdelight.common.registry;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import umpaz.nethersdelight.NethersDelight;
import umpaz.nethersdelight.common.world.level.levelgen.feature.PropelplantFeature;

public class NDFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, NethersDelight.MODID);

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> PROPELPLANT = FEATURES.register("propelplant", () -> new PropelplantFeature(NoneFeatureConfiguration.CODEC));
}