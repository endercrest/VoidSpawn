package com.endercrest.voidspawn;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

public class TouchTracker implements Runnable {

    public TouchTracker() {
    }

    @Override
    public void run() {
        // Folia-compatible: Process each player in their own region context
        for (Player player: Bukkit.getOnlinePlayers()) {
            // Schedule the task to run in the player's entity region
            player.getScheduler().run(VoidSpawn.getPlugin(VoidSpawn.class), task -> {
                if(player.getLocation().getBlock().getRelative(BlockFace.DOWN).getType().isSolid() && !isConflictingBlock(player.getLocation().getBlock().getRelative(BlockFace.DOWN).getType())){
                    TeleportManager.getInstance().setPlayerLocation(player, player.getLocation());
                }
            }, null);
        }
    }

    public boolean isConflictingBlock(Material mat) {
        return Tag.TRAPDOORS.isTagged(mat);
    }
}
