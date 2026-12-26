package com.lele14.universe.modules.guis;

import com.lele14.universe.utils.UtilsManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.MenuType;
import org.jetbrains.annotations.NotNull;

public class CraftCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!(sender instanceof Player p)) {

            sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande n'est utilisable seulement par un joueur !</#f22222>"));
            return true;
        }

        if (args.length == 0) {

            InventoryView view = MenuType.CRAFTING.builder().build(p);
            p.openInventory(view);

            p.sendMessage(UtilsManager.format("<#78f09a>✔ Vous avez ouvert la table de craft !</#78f09a>"));
            return true;
        }

        sender.sendMessage(UtilsManager.format("<#f22222>✘ La commande n'a pas été correctement saisie !</#f22222>"));

        return true;
    }
}