package com.endercrest.voidspawn;

import java.util.logging.Level;

import com.endercrest.voidspawn.commands.VoidSpawnTabCompleter;
import com.endercrest.voidspawn.utils.MessageUtil;
import com.endercrest.voidspawn.utils.ServerUtil;
import org.bstats.bukkit.Metrics;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class VoidSpawn extends JavaPlugin {
    public static String prefix = "[&6VS&f] ";

    public void onEnable(){
        try {
            // This is the class we check for as it was added in 1.13 and should remain in place for the long term.
            Class.forName("org.bukkit.Tag");
        } catch (ClassNotFoundException e) {
            log("&cERROR: Unsupported version of Spigot/Paper detected!");
            log("&cERROR: Disabling plugin! Please update to latest version");
            log("&cERROR: or use an unsupported version of VoidSpawn");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        if (!this.getDescription().getVersion().contains("SNAPSHOT")) {
            Metrics metrics = new Metrics(this, 3514);
        }

        loadConfiguration();
        ConfigManager.getInstance().setUp(this);
        TeleportManager.getInstance().setUp(this);
        ModeManager.getInstance().setUp(this);
        DetectorManager.getInstance().setUp();
        getServer().getPluginManager().registerEvents(new VoidListener(this), this);
        getServer().getPluginManager().registerEvents(new QuitListener(), this);

        PluginCommand command = getCommand("voidspawn");
        CommandHandler commandHandler = new CommandHandler(this);
        command.setExecutor(commandHandler);
        command.setTabCompleter(new VoidSpawnTabCompleter(commandHandler));

        // Start touch tracker with appropriate scheduler
        if (ServerUtil.isFolia()) {
            // Folia: Use global region scheduler for repeating task
            Bukkit.getGlobalRegionScheduler().runAtFixedRate(this, task -> new TouchTracker().run(), 5, 5);
        } else {
            // Paper/Spigot: Use traditional scheduler
            Bukkit.getScheduler().runTaskTimer(this, new TouchTracker(), 5, 5);
        }

        log("&ev" + getDescription().getVersion() + " by EnderCrest enabled");
        log("&eDetected server type: " + ServerUtil.getServerType());
    }

    public void onDisable(){
        log("&ev" + getDescription().getVersion() + " saving config");
        ConfigManager.getInstance().saveConfig();
        log("&ev" + getDescription().getVersion() + " disabled");
    }

    public void loadConfiguration(){
        if(!getConfig().contains("color-logs")){
            getConfig().addDefault("color-logs", true);
        }
        getConfig().options().copyDefaults(true);
        saveConfig();
    }

    /**
     * Sends Messages to Console
     *
     * @param obj The Obj(Message)
     */
    public void log(Object obj){
        if(getConfig().getBoolean("color-logs", true)){
            getServer().getConsoleSender().sendMessage(MessageUtil.colorize("&3[&d" + getName() + "&3] &r" + obj));
        }else{
            Bukkit.getLogger().log(Level.INFO, "[" + getName() + "] " + MessageUtil.colorize((String) obj).replaceAll("(?)\u00a7([a-f0-9k-or])", ""));
        }
    }

}