package com.lele14.universe.modules.trash;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TrashCommand implements CommandExecutor {

    private final ConfigsManager configsManager;
    private final TrashInventory trashInventory;

    public TrashCommand(ConfigsManager configsManager, TrashInventory trashInventory) {

        this.configsManager = configsManager;
        this.trashInventory = trashInventory;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!configsManager.getConfigsFile().getBoolean("trash.enabled")) {

            sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande a été désactivée !</#f22222>"));
            return true;
        }

        if (!(sender instanceof Player p)) {

            sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande n'est utilisable seulement par un joueur !</#f22222>"));
            return true;
        }

        if (args.length == 0) {

            String inventoryTitle = configsManager.getConfigsFile().getString("trash.inventory-name");
            int inventorySize = configsManager.getConfigsFile().getInt("trash.size") * 9;

            if (inventoryTitle == null || (inventorySize < 9 || inventorySize > 54)) {

                sender.sendMessage(UtilsManager.format("<#f22222>✘ Une erreur interne liée à la configuration de la commande est survenue !<#f22222>"));
                return true;
            }

            // Configuration

            trashInventory.setName(UtilsManager.format(inventoryTitle));
            trashInventory.setSize(inventorySize);

            // PlaceHolder = Récupération de la valeur
            if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {

                inventoryTitle = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(p, inventoryTitle);
                trashInventory.setName(UtilsManager.format(inventoryTitle));
            }

            trashInventory.openInventory(p);
            return true;
        }

        sender.sendMessage(UtilsManager.format("<#f22222>✘ La commande n'a pas été correctement saisie !</#f22222>"));
        return true;
    }
}