package com.lele14.universe;

import com.lele14.universe.commands.UniverseCoreCommand;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class UniverseCore extends JavaPlugin {

    private ConfigsManager configsManager;
    private ModulesLoader modulesLoader;

    @Override
    public void onEnable() {

        getComponentLogger().info(UtilsManager.format("<#78f09a>Démarrage de UniverseCore...</#78f09a>"));

        this.configsManager = new ConfigsManager(this);
        configsManager.loadConfigs();

        getCommand("universecore").setExecutor(new UniverseCoreCommand(configsManager));
        getCommand("universecore").setTabCompleter(new UniverseCoreCommand(configsManager));

        this.modulesLoader = new ModulesLoader(this);
        modulesLoader.registerModules();

        getComponentLogger().info(UtilsManager.format("<#78f09a>UniverseCore a terminé de démarrer !</#78f09a>"));

    }

    @Override
    public void onDisable() {

        getComponentLogger().info(UtilsManager.format("<#78f09a>Le plugin UniverseCore s'est éteint avec succès !</#78f09a>"));
    }

    public ConfigsManager getConfigsManager() { return this.configsManager; }
}