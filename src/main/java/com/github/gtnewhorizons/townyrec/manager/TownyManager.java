package com.github.gtnewhorizons.townyrec.manager;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import com.github.gtnewhorizons.townyrec.data.ChunkClaim;
import com.github.gtnewhorizons.townyrec.data.Nation;
import com.github.gtnewhorizons.townyrec.data.Spy;
import com.github.gtnewhorizons.townyrec.data.Town;
import com.github.gtnewhorizons.townyrec.data.War;

public class TownyManager {

    private static final TownyManager INSTANCE = new TownyManager();

    private Map<UUID, Town> towns = new HashMap<>();
    private Map<UUID, Nation> nations = new HashMap<>();
    private Map<UUID, War> wars = new HashMap<>();
    private Set<ChunkClaim> chunkClaims = new HashSet<>();
    private Map<UUID, Spy> spies = new HashMap<>();
    private Map<UUID, UUID> playerTowns = new HashMap<>();
    private Map<UUID, UUID> playerNations = new HashMap<>();

    private TownyManager() {
    }

    public static TownyManager getInstance() {
        return INSTANCE;
    }

    public void addTown(Town town) {
        towns.put(town.getUUID(), town);
    }

    public Town getTown(UUID uuid) {
        return towns.get(uuid);
    }

    public Town getTownByName(String name) {
        return towns.values().stream().filter(t -> t.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public Map<UUID, Town> getAllTowns() {
        return towns;
    }

    public void removeTown(UUID uuid) {
        towns.remove(uuid);
    }

    public void addNation(Nation nation) {
        nations.put(nation.getUUID(), nation);
    }

    public Nation getNation(UUID uuid) {
        return nations.get(uuid);
    }

    public Nation getNationByName(String name) {
        return nations.values().stream().filter(n -> n.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public Map<UUID, Nation> getAllNations() {
        return nations;
    }

    public void removeNation(UUID uuid) {
        nations.remove(uuid);
    }

    public void addWar(War war) {
        wars.put(war.getUUID(), war);
    }

    public War getWar(UUID uuid) {
        return wars.get(uuid);
    }

    public Map<UUID, War> getAllWars() {
        return wars;
    }

    public void removeWar(UUID uuid) {
        wars.remove(uuid);
    }

    public void claimChunk(ChunkClaim claim) {
        chunkClaims.add(claim);
    }

    public ChunkClaim getClaimAt(int chunkX, int chunkZ, int worldId) {
        return chunkClaims.stream()
            .filter(c -> c.getChunkX() == chunkX && c.getChunkZ() == chunkZ && c.getWorldId() == worldId)
            .findFirst()
            .orElse(null);
    }

    public Set<ChunkClaim> getClaimsForTown(UUID townUUID) {
        Set<ChunkClaim> result = new HashSet<>();
        for (ChunkClaim claim : chunkClaims) {
            if (claim.getTown().equals(townUUID)) {
                result.add(claim);
            }
        }
        return result;
    }

    public void unclaimChunk(ChunkClaim claim) {
        chunkClaims.remove(claim);
    }

    public void addSpy(Spy spy) {
        spies.put(spy.getUUID(), spy);
    }

    public Spy getSpy(UUID uuid) {
        return spies.get(uuid);
    }

    public Spy getSpyByPlayer(UUID playerUUID) {
        return spies.values().stream().filter(s -> s.getSpyPlayer().equals(playerUUID)).findFirst().orElse(null);
    }

    public void removeSpy(UUID uuid) {
        spies.remove(uuid);
    }

    public void setPlayerTown(UUID playerUUID, UUID townUUID) {
        playerTowns.put(playerUUID, townUUID);
    }

    public UUID getPlayerTown(UUID playerUUID) {
        return playerTowns.get(playerUUID);
    }

    public void removePlayerTown(UUID playerUUID) {
        playerTowns.remove(playerUUID);
    }

    public void setPlayerNation(UUID playerUUID, UUID nationUUID) {
        playerNations.put(playerUUID, nationUUID);
    }

    public UUID getPlayerNation(UUID playerUUID) {
        return playerNations.get(playerUUID);
    }

    public void removePlayerNation(UUID playerUUID) {
        playerNations.remove(playerUUID);
    }
}
