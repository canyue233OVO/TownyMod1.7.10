package com.github.gtnewhorizons.townyrec.data;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class Town {

    private UUID uuid;
    private String name;
    private UUID mayor;
    private Set<UUID> residents = new HashSet<>();
    private Set<UUID> assistants = new HashSet<>();
    private UUID nation;
    private long bankBalance = 0;
    private long population = 0;
    private long workablePopulation = 0;
    private Set<ChunkClaim> claimedChunks = new HashSet<>();
    private Map<String, Long> regionProductivity = new HashMap<>();
    private Map<String, Long> regionPopulation = new HashMap<>();

    public Town(UUID uuid, String name, UUID mayor) {
        this.uuid = uuid;
        this.name = name;
        this.mayor = mayor;
    }

    public UUID getUUID() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public UUID getMayor() {
        return mayor;
    }

    public Set<UUID> getResidents() {
        return residents;
    }

    public Set<UUID> getAssistants() {
        return assistants;
    }

    public UUID getNation() {
        return nation;
    }

    public void setNation(UUID nation) {
        this.nation = nation;
    }

    public long getBankBalance() {
        return bankBalance;
    }

    public void setBankBalance(long balance) {
        this.bankBalance = balance;
    }

    public void addBalance(long amount) {
        this.bankBalance += amount;
    }

    public long getPopulation() {
        return population;
    }

    public void setPopulation(long population) {
        this.population = population;
    }

    public long getWorkablePopulation() {
        return workablePopulation;
    }

    public void setWorkablePopulation(long workablePopulation) {
        this.workablePopulation = workablePopulation;
    }

    public Set<ChunkClaim> getClaimedChunks() {
        return claimedChunks;
    }

    public Map<String, Long> getRegionProductivity() {
        return regionProductivity;
    }

    public Map<String, Long> getRegionPopulation() {
        return regionPopulation;
    }
}
