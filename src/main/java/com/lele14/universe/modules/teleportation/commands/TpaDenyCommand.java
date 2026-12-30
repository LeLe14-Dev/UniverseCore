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

public class TpaDenyCommand implements CommandExecutor {

    private final ConfigsManager configsManager;
    private final TeleportationManager teleportationManager;

    public TpaDenyCommand(ConfigsManager configsManager, TeleportationManager teleportationManager) {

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

            // Vérifier si une demande de téléportation est en cours

            for (TeleportationRequest request : teleportationManager.getRequests()) {

                Player target = request.getTarget();
                if (target == null) continue;

                if (target.equals(p) && !request.isExpired()) {

                    teleportationManager.removeRequest(request);

                    Player requestSender = request.getSender();

                    if (requestSender != null) {

                        p.sendMessage(UtilsManager.format("<#78f09a>✔ Vous avez refusé la demande de téléportation de " + requestSender.getName() + " !</#78f09a>"));
                        requestSender.sendMessage(UtilsManager.format("<#f22222>✘ " + p.getName() + " a refusé votre demande de téléportation !</#f22222>"));
                        return true;
                    }

                    p.sendMessage(UtilsManager.format("<#78f09a>✔ Vous avez refusé une demande de téléportation !</#78f09a>"));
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