package com.github.gtnewhorizons.townyrec.data;

import java.util.UUID;

public class ChunkClaim {

    private int chunkX;
    private int chunkZ;
    private int worldId;
    private UUID town;
    private String regionType;
    private long health;

    public static final String REGION_RESIDENTIAL = "residential";
    public static final String REGION_MINING = "mining";
    public static final String REGION_ADMIN = "admin";
    public static final String REGION_INDUSTRIAL = "industrial";
    public static final String REGION_RESEARCH = "research";

    public ChunkClaim(int chunkX, int chunkZ, int worldId, UUID town, String regionType) {
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.worldId = worldId;
        this.town = town;
        this.regionType = regionType;
        this.health = 12;
    }

    public int getChunkX() {
        return chunkX;
    }

    public int getChunkZ() {
        return chunkZ;
    }

    public int getWorldId() {
        return worldId;
    }

    public UUID getTown() {
        return town;
    }

    public String getRegionType() {
        return regionType;
    }

    public void setRegionType(String regionType) {
        this.regionType = regionType;
    }

    public long getHealth() {
        return health;
    }

    public void setHealth(long health) {
        this.health = health;
    }

    public void damageHealth(long damage) {
        this.health = Math.max(0, health - damage);
    }

    public void healHealth(long heal) {
        this.health = Math.min(12, health + heal);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ChunkClaim)) {
            return false;
        }
        ChunkClaim other = (ChunkClaim) obj;
        return chunkX == other.chunkX && chunkZ == other.chunkZ && worldId == other.worldId;
    }

    @Override
    public int hashCode() {
        return (chunkX * 31 + chunkZ) * 31 + worldId;
    }
}
