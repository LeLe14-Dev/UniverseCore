package com.lele14.universe.modules.teleportation;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.UniverseCore;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TeleportationManager implements Listener {

    private final UniverseCore plugin;
    private final ConfigsManager configsManager;

    private final List<TeleportationRequest> requests = new ArrayList<>();
    private BukkitTask checkingTask;


    public TeleportationManager(UniverseCore plugin, ConfigsManager configsManager) {

        this.plugin = plugin;
        this.configsManager = configsManager;
    }


    // Envoyer une requête de téléportation
    public void sendRequest(Player sender, Player target, TeleportationType tpType) {

        int expiration = configsManager.getConfigsFile().getInt("teleportation.expiration-time");

        TeleportationRequest request = new TeleportationRequest(sender, target, tpType, expiration);
        requests.add(request);

    }


    // Supprimer une requête de téléportation
    public void removeRequest(TeleportationRequest request) {

        requests.remove(request);
    }


    // Supprimer une requête à la déconnexion de l'un des deux joueurs.
    @EventHandler
    public void onQuit(PlayerQuitEvent e) {

        Player player = e.getPlayer();
        UUID uuid = player.getUniqueId();

        for (int i = requests.size() - 1; i >= 0; i--) {
            TeleportationRequest request = requests.get(i);

            if (request.getSender().equals(uuid) || request.getTarget().equals(uuid)) {
                requests.remove(i);
            }
        }
    }


    // Supprimer toutes les requêtes expirées
    public void cleanupRequests() {

        for (int i = requests.size() - 1; i >= 0; i--) {

            if (requests.get(i).isExpired()) {
                requests.remove(i);
            }
        }
    }


    // Lancer le checker de requêtes. (15s d'intervalle)
    public void startChecker() {

        stopChecker();

        BukkitTask task = Bukkit.getScheduler().runTaskTimer(plugin, this::cleanupRequests, 300L, 300L);
        this.checkingTask = task;

    }


    // Stop le checker de requêtes.
    public void stopChecker() {

        if (checkingTask != null) {

            checkingTask.cancel();
            checkingTask = null;
        }
    }


    // Récupérer la liste des requêtes actives
    public List<TeleportationRequest> getRequests() { return requests; }
}