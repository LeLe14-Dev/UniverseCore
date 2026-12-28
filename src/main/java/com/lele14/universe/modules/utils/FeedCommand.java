package com.lele14.universe.modules.utils;

import com.lele14.universe.utils.UtilsManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class FeedCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!(sender instanceof Player p)) {

            sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande n'est utilisable seulement par un joueur !</#f22222>"));
            return true;
        }

        if (args.length == 0) {

            p.setFoodLevel(20);
            p.setSaturation(20.0f);
            p.setExhaustion(0.0f);
            p.sendMessage(UtilsManager.format("<#78f09a>✔ Votre faim a été restaurée !</#78f09a>"));
            return true;
        }

        sender.sendMessage(UtilsManager.format("<#f22222>✘ La commande n'a pas été correctement saisie !</#f22222>"));

        return true;
    }
}