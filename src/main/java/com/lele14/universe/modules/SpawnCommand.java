package com.lele14.universe.modules;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.UniverseCore;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SpawnCommand implements CommandExecutor {

    private final ConfigsManager configsManager;
    private final UniverseCore plugin;

    public SpawnCommand(ConfigsManager configsManager, UniverseCore plugin) {

        this.configsManager = configsManager;
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (!configsManager.getConfigsFile().getBoolean("spawn.enabled")) {

            sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande a été désactivée !</#f22222>"));
            return true;
        }

        if (args.length == 0) {

            if (!(sender instanceof Player p)) {

                sender.sendMessage(UtilsManager.format("<#f22222>✘ Cette commande n'est utilisable seulement par un joueur !</#f22222>"));
                return true;
            }



            List<Integer> coordinates = configsManager.getConfigsFile().getIntegerList("spawn.location");
            String worldName = configsManager.getConfigsFile().getString("spawn.world");

            if (worldName == null) {

                sender.sendMessage(UtilsManager.format("<#f22222>✘ Une erreur interne liée à la configuration de la commande est survenue !<#f22222>"));
                return true;
            }

            World world = Bukkit.getWorld(worldName);
            Location location = new Location(world, coordinates.getFirst(), coordinates.get(1), coordinates.get(2));

            if (world == null) {

                sender.sendMessage(UtilsManager.format("<#f22222>✘ Une erreur interne liée à la configuration de la commande est survenue !<#f22222>"));
                return true;
            }

            // Téléportation

            if (p.hasPermission("universe.commands.spawn.bypass")){

                p.sendMessage(UtilsManager.format("<#d2d9d9>➤ Téléportation en cours !"));
                p.teleport(location);
                return true;
            }

            new BukkitRunnable() {

                private int seconds = configsManager.getConfigsFile().getInt("spawn.cooldown");
                private final Location playerLocation = p.getLocation().toBlockLocation();

                @Override
                public void run() {

                    if (!p.isOnline()) {

                        cancel();
                        return;
                    }

                    if (seconds == 0) {

                        p.sendMessage(UtilsManager.format("<#d2d9d9>➤ Téléportation en cours !"));
                        p.teleport(location);
                        cancel();
                        return;
                    }

                    if (!p.getLocation().toBlockLocation().equals(playerLocation) && configsManager.getConfigsFile().getBoolean("spawn.no-mouvement")) {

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

        sender.sendMessage(UtilsManager.format("<#f22222>✘ La commande n'a pas été correctement saisie !</#f22222>"));

        return true;
    }
}