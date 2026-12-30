package com.lele14.universe.modules.teleportation.commands;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.modules.teleportation.TeleportationManager;
import com.lele14.universe.modules.teleportation.TeleportationRequest;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TpaCancelCommand implements CommandExecutor {

    private final ConfigsManager configsManager;
    private final TeleportationManager teleportationManager;

    public TpaCancelCommand(ConfigsManager configsManager, TeleportationManager teleportationManager) {

        this.configsManager = configsManager;
        this.teleportationManager = teleportationManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!configsManager.getConfigsFile().getBoolean("teleportation.enabled")) {

            sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande a été désactivée !</#f22222>"));
            return true;
        }

        if (args.length == 0) {

            if (!(sender instanceof Player p)) {

                sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande n'est utilisable seulement par un joueur !</#f22222>"));
                return true;
            }

            // Vérifier si le joueur à une demande de téléportation / invitation de téléportation envoyée par lui.

            for (TeleportationRequest request : teleportationManager.getRequests()) {

                Player element = request.getSender();
                if (element == null) continue;

                if (element.equals(p) && !request.isExpired()) {

                    teleportationManager.removeRequest(request);
                    p.sendMessage(UtilsManager.format("<#78f09a>✔ Vous avez annulé votre demande de téléportation !</#78f09a>"));

                    Player target = request.getTarget();
                    if (target != null) {

                        target.sendMessage(UtilsManager.format("<#d2d9d9>➤ " + p.getName() + " a annulé sa demande de téléportation !</#d2d9d9>"));
                    }

                    return true;
                }
            }

            p.sendMessage(UtilsManager.format("<#f22222>✘ Vous n'avez aucune demande de téléportation en cours !</#f22222>"));
            return true;
        }

        sender.sendMessage(UtilsManager.format("<#f22222>✘ La commande n'a pas été correctement saisie !</#f22222>"));
        return true;
    }
}