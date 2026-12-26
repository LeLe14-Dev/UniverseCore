package com.lele14.universe.modules;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class WelcomeMessageListener implements Listener {

    private final ConfigsManager configsManager;

    public WelcomeMessageListener(ConfigsManager configsManager) {

        this.configsManager = configsManager;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {

        FileConfiguration configs = configsManager.getConfigsFile();

        if (configs.getBoolean("welcome-message.enabled") && !e.getPlayer().hasPlayedBefore()) {

            String message = configs.getString("welcome-message.message");
            if (message == null) return;

            // PlaceHolders
            String result = message.replace("{player}", e.getPlayer().getName());

            Bukkit.broadcast(UtilsManager.format(result));
        }
    }
}