package com.github.gtnewhorizons.townyrec;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.FMLCommonHandler;
import net.minecraftforge.common.MinecraftForge;

import com.github.gtnewhorizons.townyrec.command.CommandNation;
import com.github.gtnewhorizons.townyrec.command.CommandSpy;
import com.github.gtnewhorizons.townyrec.command.CommandTown;
import com.github.gtnewhorizons.townyrec.command.CommandTownyAdmin;
import com.github.gtnewhorizons.townyrec.command.CommandWar;
import com.github.gtnewhorizons.townyrec.event.PlayerEventHandler;
import com.github.gtnewhorizons.townyrec.listener.WorldTickListener;

public class CommonProxy {

    public void preInit(FMLPreInitializationEvent event) {
        Config.synchronizeConfiguration(event.getSuggestedConfigurationFile());

        TownyRecreation.LOG.info("Towny Recreation mod starting...");
        TownyRecreation.LOG.info("Version: " + Tags.VERSION);
    }

    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new PlayerEventHandler());
        MinecraftForge.EVENT_BUS.register(new WorldTickListener());
        FMLCommonHandler.instance().bus().register(new PlayerEventHandler());
        FMLCommonHandler.instance().bus().register(new WorldTickListener());
    }

    public void postInit(FMLPostInitializationEvent event) {
    }

    public void serverStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandTown());
        event.registerServerCommand(new CommandNation());
        event.registerServerCommand(new CommandWar());
        event.registerServerCommand(new CommandSpy());
        event.registerServerCommand(new CommandTownyAdmin());
    }
}
