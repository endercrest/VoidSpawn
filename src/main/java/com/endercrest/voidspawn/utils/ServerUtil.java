package com.endercrest.voidspawn.utils;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.concurrent.CompletableFuture;

/**
 * Utility for detecting server type and handling cross-compatibility
 */
public class ServerUtil {
    private static Boolean isFolia = null;

    /**
     * Check if the server is running Folia
     * @return true if Folia, false if Paper/Spigot
     */
    public static boolean isFolia() {
        if (isFolia == null) {
            try {
                Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
                isFolia = true;
            } catch (ClassNotFoundException e) {
                isFolia = false;
            }
        }
        return isFolia;
    }

    /**
     * Teleport a player using the appropriate method for the server type
     * @param player The player to teleport
     * @param location The location to teleport to
     * @return CompletableFuture that completes when teleport is done
     */
    public static CompletableFuture<Boolean> teleport(Player player, Location location) {
        if (isFolia()) {
            // Use async teleport for Folia
            return player.teleportAsync(location);
        } else {
            // Use sync teleport for Paper/Spigot and complete immediately
            boolean result = player.teleport(location);
            return CompletableFuture.completedFuture(result);
        }
    }

    /**
     * Get server type name
     * @return "Folia" or "Paper/Spigot"
     */
    public static String getServerType() {
        return isFolia() ? "Folia" : "Paper/Spigot";
    }
}
