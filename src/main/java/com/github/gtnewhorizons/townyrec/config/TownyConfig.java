package com.github.gtnewhorizons.townyrec.config;

public class TownyConfig {

    public static class Population {
        public static final int CONVERSION_RATE = 10;
        public static final int WORKABLE_CONVERSION_RATE = 5;
        public static final int CHUNK_CLAIM_MULTIPLIER = 100;
        public static final int SPY_LIMIT_MULTIPLIER = 1000;
    }

    public static class Region {
        public static final long RESIDENTIAL_PRODUCTION_TIME = 3600000;
        public static final long MINING_PRODUCTION_TIME = 1800000;
        public static final long RESEARCH_PRODUCTION_TIME = 5400000;
        public static final long INDUSTRIAL_PRODUCTION_TIME = 7200000;
    }

    public static class War {
        public static final long MAX_DURATION = 7 * 24 * 3600000;
        public static final int TERRITORY_HEALTH = 12;
        public static final int CORE_HEALTH = 60;
        public static final int HEALTH_CHECK_INTERVAL = 5000;

        public static class Casus {
            public static final long IDEOLOGY_DURATION = 7 * 24 * 3600000;
            public static final long EXPANSION_DURATION = 7 * 24 * 3600000;
            public static final long CORE_DURATION = 3 * 24 * 3600000;
            public static final long IDEOLOGICAL_SUPPORT_DURATION = 5 * 24 * 3600000;
            public static final long REVENGE_DURATION = 3 * 24 * 3600000;
            public static final long PREVIOUS_WAR_DURATION = 24 * 3600000;
            public static final long REBELLION_DURATION = 3600000;
        }
    }

    public static class Spy {
        public static final long ACTION_COOLDOWN = 3 * 3600000;
        public static final int MAX_ACTIVITY_BEFORE_STRIKE = 10;
        public static final int TECH_STEAL_AMOUNT = 50;
    }

    public static class Treaty {
        public static final int TREATY_SLOTS_PER_NATION = 7;
        public static final double REPARATION_PERCENTAGE = 0.125;
        public static final int HUMILIATION_DURATION = 3 * 24 * 3600000;

        public static class Scores {
            public static final double KILL_SCORE = 0.1;
            public static final double TERRITORY_SCORE = 5.0;
            public static final double TOWN_ELIMINATION_SCORE = 80.0;
            public static final double NATION_ELIMINATION_SCORE = 300.0;
        }
    }
}
