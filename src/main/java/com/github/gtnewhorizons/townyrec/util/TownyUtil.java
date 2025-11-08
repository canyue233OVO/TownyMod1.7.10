package com.github.gtnewhorizons.townyrec.util;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.github.gtnewhorizons.townyrec.data.ChunkClaim;

public class TownyUtil {

    public static Set<ChunkClaim> getAdjacentChunks(int chunkX, int chunkZ, int worldId) {
        Set<ChunkClaim> adjacent = new HashSet<>();
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                if (x == 0 && z == 0) {
                    continue;
                }
                ChunkClaim claim = new ChunkClaim(chunkX + x, chunkZ + z, worldId, null, null);
                adjacent.add(claim);
            }
        }
        return adjacent;
    }

    public static double calculatePopulationRatio(long current, long capacity) {
        if (capacity == 0) {
            return 0;
        }
        return (double) current / capacity;
    }

    public static long calculateTreatyScore(String action, Object... params) {
        switch (action) {
            case "kill":
                return 1;
            case "territory":
                return 5;
            case "town":
                return 80;
            case "nation":
                return 300;
            default:
                return 0;
        }
    }

    public static boolean isWeekend() {
        long currentTime = System.currentTimeMillis();
        int dayOfWeek = (int) ((currentTime / 86400000 + 4) % 7);
        return dayOfWeek >= 5;
    }

    public static boolean isWarTime() {
        long currentTime = System.currentTimeMillis();
        int hour = (int) ((currentTime / 3600000) % 24);
        return hour >= 6 && hour <= 22;
    }

    public static String formatTime(long millis) {
        long seconds = millis / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;

        if (days > 0) {
            return days + "d " + (hours % 24) + "h";
        } else if (hours > 0) {
            return hours + "h " + (minutes % 60) + "m";
        } else if (minutes > 0) {
            return minutes + "m " + (seconds % 60) + "s";
        } else {
            return seconds + "s";
        }
    }
}
