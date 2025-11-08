package com.github.gtnewhorizons.townyrec.manager;

import java.util.UUID;

import com.github.gtnewhorizons.townyrec.data.Nation;
import com.github.gtnewhorizons.townyrec.data.Town;

public class EconomyManager {

    private static final EconomyManager INSTANCE = new EconomyManager();

    private EconomyManager() {
    }

    public static EconomyManager getInstance() {
        return INSTANCE;
    }

    public void transferFromTownToNation(UUID townUUID, long amount) {
        TownyManager manager = TownyManager.getInstance();
        Town town = manager.getTown(townUUID);

        if (town == null || amount > town.getBankBalance()) {
            return;
        }

        town.addBalance(-amount);

        UUID nationUUID = town.getNation();
        if (nationUUID != null) {
            Nation nation = manager.getNation(nationUUID);
            if (nation != null) {
                nation.addBalance(amount);
            }
        }
    }

    public void transferFromNationToTown(UUID nationUUID, UUID townUUID, long amount) {
        TownyManager manager = TownyManager.getInstance();
        Nation nation = manager.getNation(nationUUID);

        if (nation == null || amount > nation.getBankBalance()) {
            return;
        }

        nation.addBalance(-amount);

        Town town = manager.getTown(townUUID);
        if (town != null) {
            town.addBalance(amount);
        }
    }

    public long calculateReparations(long treasuryAmount) {
        return (long) (treasuryAmount * 0.125);
    }

    public long calculatePuppetTribute(long treasuryAmount) {
        return (long) (treasuryAmount * 0.04);
    }

    public long calculateTownValue(Town town) {
        long chunks = town.getClaimedChunks().size();
        long population = town.getPopulation();
        long bank = town.getBankBalance();

        return (chunks * 100) + (population * 10) + bank;
    }

    public long calculateNationValue(Nation nation) {
        TownyManager manager = TownyManager.getInstance();
        long value = nation.getBankBalance();

        for (UUID townUUID : nation.getMembers()) {
            Town town = manager.getTown(townUUID);
            if (town != null) {
                value += calculateTownValue(town);
            }
        }

        return value;
    }

    public void processDailyIncome() {
        TownyManager manager = TownyManager.getInstance();

        for (Town town : manager.getAllTowns().values()) {
            long regionCount = town.getClaimedChunks().size();
            long income = regionCount * 10;

            town.addBalance(income);
        }

        for (Nation nation : manager.getAllNations().values()) {
            long cityCount = nation.getMembers().size();
            long income = cityCount * 50;

            nation.addBalance(income);
        }
    }

    public void processMaintenanceCosts() {
        TownyManager manager = TownyManager.getInstance();

        for (Town town : manager.getAllTowns().values()) {
            long population = town.getPopulation();
            long maintenanceCost = population / 100;

            if (town.getBankBalance() >= maintenanceCost) {
                town.addBalance(-maintenanceCost);
            }
        }

        for (Nation nation : manager.getAllNations().values()) {
            long memberCount = nation.getMembers().size();
            long maintenanceCost = memberCount * 100;

            if (nation.getBankBalance() >= maintenanceCost) {
                nation.addBalance(-maintenanceCost);
            }
        }
    }
}
