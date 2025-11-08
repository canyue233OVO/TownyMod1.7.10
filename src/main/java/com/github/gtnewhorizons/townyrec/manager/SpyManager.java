package com.github.gtnewhorizons.townyrec.manager;

import java.util.UUID;

import com.github.gtnewhorizons.townyrec.config.TownyConfig;
import com.github.gtnewhorizons.townyrec.data.Spy;

public class SpyManager {

    private static final SpyManager INSTANCE = new SpyManager();

    private SpyManager() {
    }

    public static SpyManager getInstance() {
        return INSTANCE;
    }

    public void processSpy(UUID spyUUID) {
        TownyManager manager = TownyManager.getInstance();
        Spy spy = manager.getSpy(spyUUID);

        if (spy == null) {
            return;
        }

        if (!spy.canPerformAction()) {
            return;
        }

        spy.setLastActionTime(System.currentTimeMillis());
        spy.incrementActivityCount();

        if (spy.getActivityCount() >= TownyConfig.Spy.MAX_ACTIVITY_BEFORE_STRIKE) {
            spy.setStatus(Spy.STATUS_DISCOVERED);
        }
    }

    public int stealTech(UUID targetNationUUID) {
        return TownyConfig.Spy.TECH_STEAL_AMOUNT;
    }

    public void performInfiltration(UUID spyUUID) {
        TownyManager manager = TownyManager.getInstance();
        Spy spy = manager.getSpy(spyUUID);

        if (spy == null) {
            return;
        }

        if (Math.random() < 0.3) {
            spy.setStatus(Spy.STATUS_DISCOVERED);
        }
    }

    public void strikeNow(UUID spyUUID) {
        TownyManager manager = TownyManager.getInstance();
        Spy spy = manager.getSpy(spyUUID);

        if (spy == null) {
            return;
        }

        spy.setStatus(Spy.STATUS_DISCOVERED);
    }
}
