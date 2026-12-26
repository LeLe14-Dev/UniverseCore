package com.lele14.universe.modules;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ConnectionListener implements Listener {

    private final ConfigsManager configsManager;

    public ConnectionListener(ConfigsManager configsManager) {

        this.configsManager = configsManager;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onJoin(PlayerJoinEvent e) {

        if (configsManager.getConfigsFile().getBoolean("connection-messages.join-enabled")) {

            String message = configsManager.getConfigsFile().getString("connection-messages.join-message");

            if (message == null || message.isBlank()) {

                e.joinMessage(null);
                return;
            }

            String result = message.replace("{player}", e.getPlayer().getName());
            
            e.joinMessage(UtilsManager.format(result));
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onQui(PlayerQuitEvent e) {

        if (configsManager.getConfigsFile().getBoolean("connection-messages.quit-enabled")) {

            String message = configsManager.getConfigsFile().getString("connection-messages.quit-message");

            if (message == null || message.isBlank()) {

                e.quitMessage(null);
                return;
            }

            String result = message.replace("{player}", e.getPlayer().getName());

            e.quitMessage(UtilsManager.format(result));
        }

    }
}