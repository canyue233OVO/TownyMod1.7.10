package com.github.gtnewhorizons.townyrec.listener;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import com.github.gtnewhorizons.townyrec.manager.PopulationManager;
import com.github.gtnewhorizons.townyrec.manager.WarManager;

public class WorldTickListener {

    private static long tickCounter = 0;
    private static final long POPULATION_UPDATE_INTERVAL = 72000;
    private static final long WAR_UPDATE_INTERVAL = 100;

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            tickCounter++;

            if (tickCounter % WAR_UPDATE_INTERVAL == 0) {
                WarManager.getInstance().processWarUpdates();
            }

            if (tickCounter % POPULATION_UPDATE_INTERVAL == 0) {
                PopulationManager.getInstance().updatePopulations(tickCounter);
            }
        }
    }
}
