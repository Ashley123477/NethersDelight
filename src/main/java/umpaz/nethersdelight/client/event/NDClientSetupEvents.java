package umpaz.nethersdelight.client.event;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.common.EventBusSubscriber;
import umpaz.nethersdelight.NethersDelight;
import umpaz.nethersdelight.client.renderer.StoveRenderer;
import umpaz.nethersdelight.common.block.entity.BlackstoneStoveBlockEntity;
import umpaz.nethersdelight.common.registry.NDBlockEntityTypes;

@EventBusSubscriber(modid = NethersDelight.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NDClientSetupEvents {

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(NDBlockEntityTypes.BLACKSTONE_STOVE.get(), StoveRenderer<BlackstoneStoveBlockEntity>::new);
    }
}
