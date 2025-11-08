package com.github.gtnewhorizons.townyrec.data;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class Nation {

    private UUID uuid;
    private String name;
    private UUID leader;
    private Set<UUID> members = new HashSet<>();
    private Set<UUID> assistants = new HashSet<>();
    private UUID capital;
    private long bankBalance = 0;
    private String ideology;
    private Map<String, Boolean> policies = new HashMap<>();
    private Set<UUID> techs = new HashSet<>();
    private Set<String> decisions = new HashSet<>();

    public Nation(UUID uuid, String name, UUID leader) {
        this.uuid = uuid;
        this.name = name;
        this.leader = leader;
    }

    public UUID getUUID() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public UUID getLeader() {
        return leader;
    }

    public Set<UUID> getMembers() {
        return members;
    }

    public Set<UUID> getAssistants() {
        return assistants;
    }

    public UUID getCapital() {
        return capital;
    }

    public void setCapital(UUID capital) {
        this.capital = capital;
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

    public String getIdeology() {
        return ideology;
    }

    public void setIdeology(String ideology) {
        this.ideology = ideology;
    }

    public Map<String, Boolean> getPolicies() {
        return policies;
    }

    public Set<UUID> getTechs() {
        return techs;
    }

    public Set<String> getDecisions() {
        return decisions;
    }
}
