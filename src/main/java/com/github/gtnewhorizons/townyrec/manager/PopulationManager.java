package com.github.gtnewhorizons.townyrec.manager;

import java.util.UUID;

import com.github.gtnewhorizons.townyrec.config.TownyConfig;
import com.github.gtnewhorizons.townyrec.data.Town;

public class PopulationManager {

    private static final PopulationManager INSTANCE = new PopulationManager();

    private PopulationManager() {
    }

    public static PopulationManager getInstance() {
        return INSTANCE;
    }

    public void updatePopulations(long worldTime) {
        TownyManager townyManager = TownyManager.getInstance();

        for (Town town : townyManager.getAllTowns().values()) {
            long population = town.getPopulation();
            long workable = (population * TownyConfig.Population.WORKABLE_CONVERSION_RATE) / 100;
            town.setWorkablePopulation(workable);

            if (worldTime % 3600 == 0) {
                produceRandomOutputs(town);
            }

            if (population > 0 && population % TownyConfig.Population.CHUNK_CLAIM_MULTIPLIER == 0) {
                town.getClaimedChunks().stream().limit(1)
                    .forEach(chunk -> chunk.healHealth(1));
            }
        }
    }

    private void produceRandomOutputs(Town town) {
        long population = town.getPopulation();
        long output = population / 1000;

        for (int i = 0; i < output; i++) {
            if (Math.random() < 0.5) {
                town.addBalance((long) (Math.random() * 100));
            }
        }
    }

    public long getMaxClaimableChunks(long population) {
        return population / TownyConfig.Population.CHUNK_CLAIM_MULTIPLIER;
    }

    public int getMaxSpies(long population) {
        return (int) (population / TownyConfig.Population.SPY_LIMIT_MULTIPLIER);
    }
}
