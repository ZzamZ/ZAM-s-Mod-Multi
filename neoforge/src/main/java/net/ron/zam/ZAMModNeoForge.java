package net.ron.zam;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(ZAMMod.MOD_ID)
public class ZAMModNeoForge {
    public ZAMModNeoForge(IEventBus modBus) {
        ZAMMod.init();
    }
}
