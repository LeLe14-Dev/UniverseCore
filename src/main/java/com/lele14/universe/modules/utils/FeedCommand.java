package com.lele14.universe.modules.utils;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FeedCommand implements CommandExecutor {

    private final ConfigsManager configsManager;
    private final Map<UUID, Long> cooldowns = new HashMap<>();

    public FeedCommand(ConfigsManager configsManager) {

        this.configsManager = configsManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!configsManager.getConfigsFile().getBoolean("feed.enabled")) {

            sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande a été désactivée !</#f22222>"));
            return true;
        }

        if (!(sender instanceof Player p)) {

            sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande n'est utilisable seulement par un joueur !</#f22222>"));
            return true;
        }

        if (args.length == 0) {

            // Vérification du Cooldown

            if (cooldowns.get(p.getUniqueId()) != null && !p.hasPermission("universe.commands.feed.bypass")) {

                long currentTime = System.currentTimeMillis() / 1000L;
                long beforeTime = cooldowns.get(p.getUniqueId()) / 1000L;

                int cooldown = configsManager.getConfigsFile().getInt("feed.cooldown");
                boolean enabled = configsManager.getConfigsFile().getBoolean("feed.enabled");

                if (!(currentTime - beforeTime >= cooldown) && enabled) {

                    p.sendMessage(UtilsManager.format("<#f22222>✘ Il vous reste encore " + UtilsManager.getStringTime(cooldown - (currentTime - beforeTime)) + " à attendre !</#f22222>"));
                    return true;
                }
                cooldowns.remove(p.getUniqueId());
            }

            p.setFoodLevel(20);
            p.setSaturation(20.0f);
            p.setExhaustion(0.0f);
            p.sendMessage(UtilsManager.format("<#78f09a>✔ Votre faim a été restaurée !</#78f09a>"));

            if (p.hasPermission("universe.commands.feed.bypass")) return true;

            cooldowns.put(p.getUniqueId(), System.currentTimeMillis());
            return true;
        }

        sender.sendMessage(UtilsManager.format("<#f22222>✘ La commande n'a pas été correctement saisie !</#f22222>"));

        return true;
    }
}