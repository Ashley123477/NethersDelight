package umpaz.nethersdelight.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.common.EventBusSubscriber;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import umpaz.nethersdelight.NethersDelight;
import umpaz.nethersdelight.data.worldgen.biome.NDBiomeModifiers;
import umpaz.nethersdelight.data.worldgen.features.NDConfiguredFeatures;
import umpaz.nethersdelight.data.worldgen.placement.NDPlacements;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = NethersDelight.MODID, bus = EventBusSubscriber.Bus.MOD)
public class NDDataGenerators
{
    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> registries = event.getLookupProvider();
        ExistingFileHelper fileHelper = event.getExistingFileHelper();

        RegistrySetBuilder registrySetBuilder = new RegistrySetBuilder()
                .add(Registries.CONFIGURED_FEATURE, NDConfiguredFeatures::bootstrap)
                .add(Registries.PLACED_FEATURE, NDPlacements::bootstrap)
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, NDBiomeModifiers::bootstrap);

        DatapackBuiltinEntriesProvider datapackProvider = generator.addProvider(event.includeServer(), new DatapackBuiltinEntriesProvider(
                output,
                registries,
                registrySetBuilder,
                Set.of(NethersDelight.MODID)
        ));
        registries = datapackProvider.getRegistryProvider();

        NDBlockTags blockTagsProvider = generator.addProvider(event.includeServer(), new NDBlockTags(output, registries, fileHelper));
        NDItemTags itemTagsProvider = generator.addProvider(event.includeServer(), new NDItemTags(output, registries, blockTagsProvider.contentsGetter(), fileHelper));
        generator.addProvider(event.includeServer(), new NDRecipes(output, registries));

        generator.addProvider(event.includeClient(), new NDLang(output));
    }
}