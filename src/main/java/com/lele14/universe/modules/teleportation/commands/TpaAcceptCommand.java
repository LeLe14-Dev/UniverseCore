package com.lele14.universe.modules.teleportation.commands;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.UniverseCore;
import com.lele14.universe.modules.teleportation.TeleportationManager;
import com.lele14.universe.modules.teleportation.TeleportationRequest;
import com.lele14.universe.modules.teleportation.TeleportationType;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

public class TpaAcceptCommand implements CommandExecutor {

    private final UniverseCore plugin;
    private final ConfigsManager configsManager;
    private final TeleportationManager teleportationManager;

    public TpaAcceptCommand(UniverseCore plugin, ConfigsManager configsManager, TeleportationManager teleportationManager) {

        this.plugin = plugin;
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

            // Vérifier si une demande de /tpa est en cours

            for (TeleportationRequest request : teleportationManager.getRequests()) {

                Player requestSender = request.getSender();
                if (requestSender == null) continue;

                Player requestTarget = request.getTarget();
                if (requestTarget == null) continue;

                if (requestTarget.equals(p) && !request.isExpired() && request.getTeleportationType().equals(TeleportationType.TPA)) {

                    teleportationManager.removeRequest(request);

                    p.sendMessage(UtilsManager.format("<#78f09a>✔ Vous avez accepté la demande de téléportation de " + requestSender.getName() + " !</#78f09a>"));
                    requestSender.sendMessage(UtilsManager.format("<#78f09a>✔ " + p.getName() + " a accepté votre demande de téléportation !</#78f09a>"));

                    // Téléportation

                    new BukkitRunnable() {

                        private int seconds = configsManager.getConfigsFile().getInt("teleportation.cooldown");
                        private final Location requestSenderLocation = requestSender.getLocation().toBlockLocation();

                        @Override
                        public void run() {

                            if (!requestSender.isOnline() || !p.isOnline()) {

                                cancel();
                                return;
                            }

                            if (seconds <= 0) {

                                requestSender.sendMessage(UtilsManager.format("<#d2d9d9>➤ Téléportation en cours !"));
                                requestSender.teleport(p);
                                cancel();
                                return;
                            }

                            if (!requestSender.getLocation().toBlockLocation().equals(requestSenderLocation) && configsManager.getConfigsFile().getBoolean("teleportation.no-mouvement")) {

                                requestSender.sendMessage(UtilsManager.format("<#f22222>✘ Vous avez bougé ! Téléportation annulée."));
                                cancel();
                                return;
                            }

                            requestSender.sendMessage(UtilsManager.format("<#d2d9d9>➤ Téléportation dans " + seconds + "s."));
                            seconds--;

                        }
                    }.runTaskTimer(plugin, 0L, 20L);
                    return true;
                }
            }







            // Vérifier si une demande de /tpahere est en cours

            for (TeleportationRequest request : teleportationManager.getRequests()) {

                Player requestSender = request.getSender();
                if (requestSender == null) continue;

                Player requestTarget = request.getTarget();
                if (requestTarget == null) continue;

                if (requestTarget.equals(p) && !request.isExpired() && request.getTeleportationType().equals(TeleportationType.TPAHERE)) {

                    teleportationManager.removeRequest(request);

                    p.sendMessage(UtilsManager.format("<#78f09a>✔ Vous avez accepté la demande de téléportation de " + requestSender.getName() + " !</#78f09a>"));
                    requestSender.sendMessage(UtilsManager.format("<#78f09a>✔ " + p.getName() + " a accepté votre demande de téléportation !</#78f09a>"));

                    // Téléportation

                    new BukkitRunnable() {

                        private int seconds = configsManager.getConfigsFile().getInt("teleportation.cooldown");
                        private final Location requestTargetLocation = p.getLocation().toBlockLocation();

                        @Override
                        public void run() {

                            if (!requestSender.isOnline() || !p.isOnline()) {

                                cancel();
                                return;
                            }

                            if (seconds <= 0) {

                                p.sendMessage(UtilsManager.format("<#d2d9d9>➤ Téléportation en cours !"));
                                p.teleport(requestSender);
                                cancel();
                                return;
                            }

                            if (!p.getLocation().toBlockLocation().equals(requestTargetLocation) && configsManager.getConfigsFile().getBoolean("teleportation.no-mouvement")) {

                                p.sendMessage(UtilsManager.format("<#f22222>✘ Vous avez bougé ! Téléportation annulée."));
                                cancel();
                                return;
                            }

                            p.sendMessage(UtilsManager.format("<#d2d9d9>➤ Téléportation dans " + seconds + "s."));
                            seconds--;

                        }
                    }.runTaskTimer(plugin, 0L, 20L);
                    return true;
                }
            }


            // Rien de bon
            p.sendMessage(UtilsManager.format("<#f22222>✘ Vous n'avez aucune demande de téléportation en cours !</#f22222>"));
            return true;

        }

        sender.sendMessage(UtilsManager.format("<#f22222>✘ La commande n'a pas été correctement saisie !</#f22222>"));
        return true;
    }
}