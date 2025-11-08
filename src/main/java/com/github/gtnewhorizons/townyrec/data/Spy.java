package com.github.gtnewhorizons.townyrec.data;

import java.util.UUID;

public class Spy {

    private UUID uuid;
    private UUID spyPlayer;
    private UUID targetNation;
    private int activityCount = 0;
    private long lastActionTime = 0;
    private String status;

    public static final String STATUS_ACTIVE = "active";
    public static final String STATUS_DISCOVERED = "discovered";
    public static final String STATUS_RETIRED = "retired";

    public Spy(UUID uuid, UUID spyPlayer, UUID targetNation) {
        this.uuid = uuid;
        this.spyPlayer = spyPlayer;
        this.targetNation = targetNation;
        this.status = STATUS_ACTIVE;
    }

    public UUID getUUID() {
        return uuid;
    }

    public UUID getSpyPlayer() {
        return spyPlayer;
    }

    public UUID getTargetNation() {
        return targetNation;
    }

    public int getActivityCount() {
        return activityCount;
    }

    public void incrementActivityCount() {
        this.activityCount++;
    }

    public long getLastActionTime() {
        return lastActionTime;
    }

    public void setLastActionTime(long time) {
        this.lastActionTime = time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean canPerformAction() {
        long timeSinceLastAction = System.currentTimeMillis() - lastActionTime;
        return timeSinceLastAction >= 3 * 3600 * 1000;
    }
}
