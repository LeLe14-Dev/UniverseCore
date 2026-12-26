package com.lele14.universe;

import org.bukkit.configuration.file.FileConfiguration;

public class ConfigsManager {

    private final UniverseCore plugin;
    private FileConfiguration configsFile;

    public ConfigsManager(UniverseCore plugin) {

        this.plugin = plugin;
    }

    public void loadConfigs() {

        plugin.saveDefaultConfig();
        reloadConfigs();
        this.configsFile = plugin.getConfig();
    }

    public void reloadConfigs() {

        plugin.reloadConfig();
        this.configsFile = plugin.getConfig();
    }

    public FileConfiguration getConfigsFile() { return this.configsFile; }
}