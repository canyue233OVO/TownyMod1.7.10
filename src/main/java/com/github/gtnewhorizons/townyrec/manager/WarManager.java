package com.github.gtnewhorizons.townyrec.manager;

import java.util.UUID;

import com.github.gtnewhorizons.townyrec.config.TownyConfig;
import com.github.gtnewhorizons.townyrec.data.War;

public class WarManager {

    private static final WarManager INSTANCE = new WarManager();

    private WarManager() {
    }

    public static WarManager getInstance() {
        return INSTANCE;
    }

    public long getJustificationDuration(String casus) {
        switch (casus) {
            case "ideology":
                return TownyConfig.War.Casus.IDEOLOGY_DURATION;
            case "expansion":
                return TownyConfig.War.Casus.EXPANSION_DURATION;
            case "core":
                return TownyConfig.War.Casus.CORE_DURATION;
            case "ideological_support":
                return TownyConfig.War.Casus.IDEOLOGICAL_SUPPORT_DURATION;
            case "revenge":
                return TownyConfig.War.Casus.REVENGE_DURATION;
            case "previous_war":
                return TownyConfig.War.Casus.PREVIOUS_WAR_DURATION;
            case "rebellion":
                return TownyConfig.War.Casus.REBELLION_DURATION;
            default:
                return 0;
        }
    }

    public void processWarUpdates() {
        TownyManager manager = TownyManager.getInstance();

        for (War war : manager.getAllWars().values()) {
            if (war.getState() == War.WarState.JUSTIFYING && war.isJustificationComplete()) {
                war.setState(War.WarState.ACTIVE);
            }

            if (war.getState() == War.WarState.ACTIVE) {
                if (System.currentTimeMillis() - war.getStartTime() > war.getDuration()) {
                    war.setState(War.WarState.RESOLVED);
                }
            }
        }
    }

    public boolean canDeclareWar() {
        long currentTime = System.currentTimeMillis();
        int hour = (int) ((currentTime / 3600000) % 24);
        return hour >= 6 && hour <= 22;
    }
}
