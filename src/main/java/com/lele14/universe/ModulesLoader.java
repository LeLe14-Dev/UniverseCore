package com.lele14.universe;

import com.lele14.universe.modules.ConnectionListener;
import com.lele14.universe.modules.SpawnCommand;
import com.lele14.universe.modules.WelcomeMessageListener;
import com.lele14.universe.modules.guis.*;
import com.lele14.universe.modules.teleportation.TeleportationManager;
import com.lele14.universe.modules.teleportation.commands.*;
import com.lele14.universe.modules.trash.TrashInventory;
import com.lele14.universe.modules.utils.FeedCommand;
import com.lele14.universe.modules.utils.HealCommand;
import com.lele14.universe.modules.trash.TrashCommand;
import com.lele14.universe.modules.utils.gamemode.AdventureCommand;
import com.lele14.universe.modules.utils.gamemode.CreativeCommand;
import com.lele14.universe.modules.utils.gamemode.SpectatorCommand;
import com.lele14.universe.modules.utils.gamemode.SurvivalCommand;
import org.checkerframework.checker.units.qual.C;

public class ModulesLoader {

    private final UniverseCore plugin;

    public ModulesLoader(UniverseCore plugin) {

        this.plugin = plugin;
    }

    public void registerModules() {

        // 1. Welcome-Message
        plugin.getServer().getPluginManager().registerEvents(new WelcomeMessageListener(plugin.getConfigsManager()), plugin);

        // 2. Spawn Command
        plugin.getCommand("spawn").setExecutor(new SpawnCommand(plugin.getConfigsManager(), plugin));

        // 3. GUIs Commands
        plugin.getCommand("craft").setExecutor(new CraftCommand());
        plugin.getCommand("furnace").setExecutor(new FurnaceCommand());
        plugin.getCommand("enderchest").setExecutor(new EnderChestCommand());
        plugin.getCommand("anvil").setExecutor(new AnvilCommand());
        plugin.getCommand("grindstone").setExecutor(new GrindStoneCommand());
        plugin.getCommand("stonecutter").setExecutor(new StoneCuterCommand());

        // UTILS

        plugin.getCommand("heal").setExecutor(new HealCommand(plugin.getConfigsManager()));
        plugin.getCommand("feed").setExecutor(new FeedCommand(plugin.getConfigsManager()));

        plugin.getCommand("gamemode0").setExecutor(new SurvivalCommand());
        plugin.getCommand("gamemode1").setExecutor(new CreativeCommand());
        plugin.getCommand("gamemode2").setExecutor(new AdventureCommand());
        plugin.getCommand("gamemode3").setExecutor(new SpectatorCommand());

        TrashInventory trashInventory = new TrashInventory();
        plugin.getCommand("trash").setExecutor(new TrashCommand(plugin.getConfigsManager(), trashInventory));
        plugin.getServer().getPluginManager().registerEvents(trashInventory, plugin);

        // 4. Modification du message de connexion / déconnexion
        plugin.getServer().getPluginManager().registerEvents(new ConnectionListener(plugin.getConfigsManager()), plugin);

        // 5. Téléportation
        TeleportationManager teleportationManager = new TeleportationManager(plugin, plugin.getConfigsManager());
        teleportationManager.startChecker();
        plugin.getServer().getPluginManager().registerEvents(teleportationManager, plugin);

        plugin.getCommand("tpa").setExecutor(new TpaCommand(plugin.getConfigsManager(), teleportationManager));
        plugin.getCommand("tpa").setTabCompleter(new TpaCommand(plugin.getConfigsManager(), teleportationManager));

        plugin.getCommand("tpahere").setExecutor(new TpaHereCommand(plugin.getConfigsManager(), teleportationManager));
        plugin.getCommand("tpahere").setTabCompleter(new TpaHereCommand(plugin.getConfigsManager(), teleportationManager));

        plugin.getCommand("tpacancel").setExecutor(new TpaCancelCommand(plugin.getConfigsManager(), teleportationManager));

        plugin.getCommand("tpadeny").setExecutor(new TpaDenyCommand(plugin.getConfigsManager(), teleportationManager));

        plugin.getCommand("tpaaccept").setExecutor(new TpaAcceptCommand(plugin, plugin.getConfigsManager(), teleportationManager));
    }
}