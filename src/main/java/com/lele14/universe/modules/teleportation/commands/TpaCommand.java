package com.lele14.universe.modules.teleportation.commands;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.modules.teleportation.TeleportationManager;
import com.lele14.universe.modules.teleportation.TeleportationRequest;
import com.lele14.universe.modules.teleportation.TeleportationType;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class TpaCommand implements CommandExecutor, TabCompleter {

    private final ConfigsManager configsManager;
    private final TeleportationManager teleportationManager;

    public TpaCommand(ConfigsManager configsManager, TeleportationManager teleportationManager) {

        this.configsManager = configsManager;
        this.teleportationManager = teleportationManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!configsManager.getConfigsFile().getBoolean("teleportation.enabled")) {

            sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande a été désactivée !</#f22222>"));
            return true;
        }

        if (args.length == 1) {

            if (!(sender instanceof Player p)) {

                sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande n'est utilisable seulement par un joueur !</#f22222>"));
                return true;
            }

            // Récupérer le joueur visé / Vérifier qu'il existe et qu'il est connecté / Vérifier si ce n'est pas lui-même

            String targetName = args[0];
            Player target = Bukkit.getPlayerExact(targetName);

            if (target == null) {

                p.sendMessage(UtilsManager.format("<#f22222>✘ Le joueur " + targetName + " n'existe pas ou n'est pas en ligne !</#f22222>"));
                return true;
            }

            if (target.equals(p)) {

                p.sendMessage(UtilsManager.format("<#f22222>✘ Vous ne pouvez pas vous envoyer une demande de téléportation à vous même !</#f22222>"));
                return true;
            }

            targetName = target.getName();

            // Vérifier si le joueur à déjà une demande de téléportation en cours

            for (TeleportationRequest request : teleportationManager.getRequests()) {

                Player element = request.getSender();
                if (element == null) continue;

                if (element.equals(p) && !request.isExpired()) {

                    p.sendMessage(UtilsManager.format("<#f22222>✘ Vous avez déjà envoyé une une demande de téléportation !</#f22222>"));
                    return true;
                }
            }

            // Good

            teleportationManager.sendRequest(p, target, TeleportationType.TPA);

            p.sendMessage(UtilsManager.format("<#78f09a>✔ Vous avez envoyé une demande de téléportation à " + targetName + " !</#78f09a>"));
            target.sendMessage(UtilsManager.format("<#d2d9d9>➤ Vous avez reçu une demande de téléportation de la part de " + p.getName() + ".</#d2d9d9>"));

            return true;
        }

        sender.sendMessage(UtilsManager.format("<#f22222>✘ La commande n'a pas été correctement saisie !</#f22222>"));
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!(sender instanceof Player p)) return List.of();

        // --- //

        if (args.length == 1) {

            List<String> players = new ArrayList<>();
            for (Player player : Bukkit.getOnlinePlayers()) players.add(player.getName());
            players.remove(p.getName());

            List<String> tab = new ArrayList<>();

            for (String element : players) {

                if (element.toLowerCase().startsWith(args[0].toLowerCase())) {

                    tab.add(element);
                }
            }
            return tab;
        }

        return List.of();
    }
}