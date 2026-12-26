package com.lele14.universe;

import com.lele14.universe.modules.SpawnCommand;
import com.lele14.universe.modules.WelcomeMessageListener;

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
    }
}