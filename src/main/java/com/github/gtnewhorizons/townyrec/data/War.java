package com.github.gtnewhorizons.townyrec.data;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class War {

    private UUID uuid;
    private UUID attacker;
    private UUID defender;
    private WarType type;
    private long startTime;
    private long justificationTime;
    private long duration;
    private Map<UUID, Long> scores = new HashMap<>();
    private Map<UUID, Set<UUID>> allianceMembers = new HashMap<>();
    private WarState state = WarState.JUSTIFYING;
    private String casus;

    public enum WarType {
        TOWN,
        NATION
    }

    public enum WarState {
        JUSTIFYING,
        ACTIVE,
        ARMISTICE,
        RESOLVED
    }

    public enum Casus {
        IDEOLOGY,
        EXPANSION,
        CORE_TERRITORY,
        IDEOLOGICAL_SUPPORT,
        REVENGE,
        PREVIOUS_WAR,
        REBELLION
    }

    public War(UUID uuid, UUID attacker, UUID defender, WarType type, long duration, String casus) {
        this.uuid = uuid;
        this.attacker = attacker;
        this.defender = defender;
        this.type = type;
        this.duration = duration;
        this.casus = casus;
        this.startTime = System.currentTimeMillis();
        this.justificationTime = this.startTime + (duration * 1000);
    }

    public UUID getUUID() {
        return uuid;
    }

    public UUID getAttacker() {
        return attacker;
    }

    public UUID getDefender() {
        return defender;
    }

    public WarType getType() {
        return type;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getJustificationTime() {
        return justificationTime;
    }

    public long getDuration() {
        return duration;
    }

    public Map<UUID, Long> getScores() {
        return scores;
    }

    public Map<UUID, Set<UUID>> getAllianceMembers() {
        return allianceMembers;
    }

    public WarState getState() {
        return state;
    }

    public void setState(WarState state) {
        this.state = state;
    }

    public String getCasus() {
        return casus;
    }

    public boolean isJustificationComplete() {
        return System.currentTimeMillis() >= justificationTime;
    }

    public long getRemainingJustificationTime() {
        return Math.max(0, justificationTime - System.currentTimeMillis());
    }
}
