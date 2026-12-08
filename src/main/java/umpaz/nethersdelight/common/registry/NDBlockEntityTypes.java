package umpaz.nethersdelight.common.registry;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import umpaz.nethersdelight.NethersDelight;
import umpaz.nethersdelight.common.block.entity.BlackstoneBlastFurnaceBlockEntity;
import umpaz.nethersdelight.common.block.entity.BlackstoneFurnaceBlockEntity;
import umpaz.nethersdelight.common.block.entity.BlackstoneStoveBlockEntity;
import umpaz.nethersdelight.common.block.entity.NetherBrickSmokerBlockEntity;

public class NDBlockEntityTypes {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, NethersDelight.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlackstoneStoveBlockEntity>> BLACKSTONE_STOVE = BLOCK_ENTITY_TYPES.register("blackstone_stove",
            () -> BlockEntityType.Builder.of(BlackstoneStoveBlockEntity::new, NDBlocks.BLACKSTONE_STOVE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlackstoneFurnaceBlockEntity>> BLACKSTONE_FURNACE = BLOCK_ENTITY_TYPES.register("blackstone_furnace",
            () -> BlockEntityType.Builder.of(BlackstoneFurnaceBlockEntity::new, NDBlocks.BLACKSTONE_FURNACE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NetherBrickSmokerBlockEntity>> NETHER_BRICK_SMOKER = BLOCK_ENTITY_TYPES.register("nether_brick_smoker",
            () -> BlockEntityType.Builder.of(NetherBrickSmokerBlockEntity::new, NDBlocks.NETHER_BRICK_SMOKER.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlackstoneBlastFurnaceBlockEntity>> BLACKSTONE_BLAST_FURNACE = BLOCK_ENTITY_TYPES.register("blackstone_blast_furnace",
            () -> BlockEntityType.Builder.of(BlackstoneBlastFurnaceBlockEntity::new, NDBlocks.BLACKSTONE_BLAST_FURNACE.get()).build(null));
}
