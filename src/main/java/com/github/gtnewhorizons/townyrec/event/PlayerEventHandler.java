package com.github.gtnewhorizons.townyrec.event;

import java.util.UUID;

import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.github.gtnewhorizons.townyrec.data.Town;
import com.github.gtnewhorizons.townyrec.manager.TownyManager;

public class PlayerEventHandler {

    @SubscribeEvent
    public void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
    }

    @SubscribeEvent
    public void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
    }

    @SubscribeEvent
    public void onPlayerDeath(net.minecraftforge.event.entity.living.LivingDeathEvent event) {
        if (!(event.entity instanceof net.minecraft.entity.player.EntityPlayer)) {
            return;
        }

        net.minecraft.entity.player.EntityPlayer player = (net.minecraft.entity.player.EntityPlayer) event.entity;
        UUID playerUUID = player.getUniqueID();

        TownyManager manager = TownyManager.getInstance();
        UUID townUUID = manager.getPlayerTown(playerUUID);

        if (townUUID == null) {
            return;
        }

        Town town = manager.getTown(townUUID);
        if (town == null) {
            return;
        }

        long workablePopulation = town.getWorkablePopulation();
        if (workablePopulation > 0) {
            town.setWorkablePopulation(workablePopulation - 1);
        } else {
            player.addChatMessage(
                new net.minecraft.util.ChatComponentText("§cYour town does not have enough workable population!"));
            event.setCanceled(true);
        }
    }
}
