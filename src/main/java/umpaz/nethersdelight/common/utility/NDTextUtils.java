package umpaz.nethersdelight.common.utility;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import umpaz.nethersdelight.NethersDelight;

public class NDTextUtils
{
    /**
     * Translation keys are prefixed with the mod id (e.g. nethersdelight.your.key.here).
     */
    public static MutableComponent getTranslation(String key, Object... args) {
        return Component.translatable(NethersDelight.MODID + "." + key, args);
    }
}
