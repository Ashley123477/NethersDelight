package umpaz.nethersdelight.common.registry;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import umpaz.nethersdelight.NethersDelight;
import umpaz.nethersdelight.common.block.*;

import java.util.function.ToIntFunction;

public class NDBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NethersDelight.MODID);

    // Workstations
    public static final DeferredBlock<Block> BLACKSTONE_STOVE = BLOCKS.register("blackstone_stove", () -> new BlackstoneStoveBlock(
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_BLACKSTONE_BRICKS).lightLevel(stoveBlockEmission(13, 9))));

    public static final DeferredBlock<Block> BLACKSTONE_FURNACE = BLOCKS.register("blackstone_furnace", () -> new BlackstoneFurnaceBlock(
            BlockBehaviour.Properties.ofFullCopy(Blocks.BLACKSTONE).requiresCorrectToolForDrops().strength(3.5F).lightLevel(furnaceBlockEmission(13))));

    public static final DeferredBlock<Block> NETHER_BRICK_SMOKER = BLOCKS.register("nether_brick_smoker", () -> new NetherBrickSmokerBlock(
            BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS).requiresCorrectToolForDrops().strength(3.5F).lightLevel(furnaceBlockEmission(13))));

    public static final DeferredBlock<Block> BLACKSTONE_BLAST_FURNACE = BLOCKS.register("blackstone_blast_furnace", () -> new BlackstoneBlastFurnaceBlock(
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_BLACKSTONE).requiresCorrectToolForDrops().strength(3.5F).lightLevel(furnaceBlockEmission(13))));

    //Decoration
    public static final DeferredBlock<Block> HOGLIN_TROPHY = BLOCKS.register("hoglin_trophy",
            () -> new HoglinMountBlock(Block.Properties.ofFullCopy(Blocks.PINK_WOOL)));
    public static final DeferredBlock<Block> STUFFED_HOGLIN = BLOCKS.register("stuffed_hoglin",
            () -> new StuffedHoglinBlock(Block.Properties.ofFullCopy(Blocks.CAKE)));
    // Composting

    public static final DeferredBlock<Block> CRIMSON_FUNGUS_COLONY = BLOCKS.register("crimson_fungus_colony",
            () -> new FungusColonyBlock(Block.Properties.ofFullCopy(Blocks.CRIMSON_FUNGUS).randomTicks(), Items.CRIMSON_FUNGUS.builtInRegistryHolder()));

    public static final DeferredBlock<Block> WARPED_FUNGUS_COLONY = BLOCKS.register("warped_fungus_colony",
            () -> new FungusColonyBlock(Block.Properties.ofFullCopy(Blocks.WARPED_FUNGUS).randomTicks(), Items.WARPED_FUNGUS.builtInRegistryHolder()));

    public static final DeferredBlock<Block> SOUL_COMPOST = BLOCKS.register("soul_compost",
            () -> new SoulCompostBlock(Block.Properties.ofFullCopy(Blocks.SOUL_SOIL).strength(1.2F).sound(SoundType.CROP)));

    public static final DeferredBlock<Block> RICH_SOUL_SOIL = BLOCKS.register("rich_soul_soil",
            () -> new RichSoulSoilBlock(Block.Properties.ofFullCopy(Blocks.SOUL_SOIL).randomTicks()));

    private static final BlockBehaviour.Properties mimicarnationBlockBehaviour = BlockBehaviour.Properties.of()
            .mapColor(MapColor.PLANT)
            .pushReaction(PushReaction.DESTROY)
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .lightLevel(state -> 8);

    public static final DeferredBlock<Block> MIMICARNATION = BLOCKS.register("mimicarnation", () -> new MimicarnationBlock
            (MobEffects.INVISIBILITY, 8, mimicarnationBlockBehaviour));

    //Propelplant
    public static final DeferredBlock<Block> PROPELPLANT_CANE = BLOCKS.register("propelplant_cane", () ->
            new PropelplantCaneBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.NETHER)
                            .pushReaction(PushReaction.DESTROY)
                            .requiresCorrectToolForDrops()
                            .noCollission()
                            .randomTicks()
                            .ignitedByLava()
                            .sound(SoundType.GRASS)
                            .strength(0.1F)
                            .lightLevel(propelplantBlockEmission(9))
            )
    );

    public static final DeferredBlock<Block> PROPELPLANT_TORCH = BLOCKS.register("propelplant_torch", () -> new TorchBlock
            (ParticleTypes.FLAME, BlockBehaviour.Properties.ofFullCopy(NDBlocks.PROPELPLANT_CANE.get()).instabreak().lightLevel((light) -> 12)));

    public static final DeferredBlock<Block> PROPELPLANT_WALL_TORCH = BLOCKS.register("propelplant_wall_torch", () -> new WallTorchBlock
            (ParticleTypes.FLAME, BlockBehaviour.Properties.ofFullCopy(NDBlocks.PROPELPLANT_CANE.get()).instabreak().lootFrom(PROPELPLANT_TORCH).lightLevel((light) -> 12)));

    public static ToIntFunction<BlockState> propelplantBlockEmission(int pearlLightValue) {
        return (state) -> {
            if (state.getValue(PropelplantCaneBlock.PEARL)) return pearlLightValue;
            return 0;
        };
    }

    public static ToIntFunction<BlockState> stoveBlockEmission(int lightValue, int soulLightValue) {
        return (state) -> {
            if (state.getValue(BlackstoneStoveBlock.SOUL)) return soulLightValue;
            if (state.getValue(BlockStateProperties.LIT)) return lightValue;
            return 0;
        };
    }

    public static ToIntFunction<BlockState> furnaceBlockEmission(int lightValue) {
        return (state) -> state.getValue(BlockStateProperties.LIT) ? lightValue : 0;
    }
}
