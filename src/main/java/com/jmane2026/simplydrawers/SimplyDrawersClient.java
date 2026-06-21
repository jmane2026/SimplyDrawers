package com.jmane2026.simplydrawers;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;

@Mod(value = SimplyDrawers.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = SimplyDrawers.MODID, value = Dist.CLIENT)
public class SimplyDrawersClient {
    public SimplyDrawersClient(ModContainer container) {
    }
}
