package com.github.gtnewhorizons.townyrec.manager;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class TechTreeManager {

    private static final TechTreeManager INSTANCE = new TechTreeManager();

    private Map<UUID, Set<UUID>> townTechs = new HashMap<>();
    private Map<UUID, Set<UUID>> nationTechs = new HashMap<>();
    private Map<UUID, TechNode> techNodes = new HashMap<>();

    private TechTreeManager() {
    }

    public static TechTreeManager getInstance() {
        return INSTANCE;
    }

    public void registerTech(UUID techId, TechNode node) {
        techNodes.put(techId, node);
    }

    public void unlockTownTech(UUID townId, UUID techId) {
        townTechs.computeIfAbsent(townId, k -> new HashSet<>()).add(techId);
    }

    public void unlockNationTech(UUID nationId, UUID techId) {
        nationTechs.computeIfAbsent(nationId, k -> new HashSet<>()).add(techId);
    }

    public boolean hasTownTech(UUID townId, UUID techId) {
        Set<UUID> techs = townTechs.get(townId);
        return techs != null && techs.contains(techId);
    }

    public boolean hasNationTech(UUID nationId, UUID techId) {
        Set<UUID> techs = nationTechs.get(nationId);
        return techs != null && techs.contains(techId);
    }

    public Set<UUID> getTownTechs(UUID townId) {
        return townTechs.getOrDefault(townId, new HashSet<>());
    }

    public Set<UUID> getNationTechs(UUID nationId) {
        return nationTechs.getOrDefault(nationId, new HashSet<>());
    }

    public static class TechNode {
        private UUID id;
        private String name;
        private String description;
        private int cost;
        private Set<UUID> prerequisites = new HashSet<>();
        private Set<UUID> provides = new HashSet<>();

        public TechNode(UUID id, String name, String description, int cost) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.cost = cost;
        }

        public UUID getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public int getCost() {
            return cost;
        }

        public Set<UUID> getPrerequisites() {
            return prerequisites;
        }

        public Set<UUID> getProvides() {
            return provides;
        }
    }
}
