package com.lele14.universe;

import com.lele14.universe.utils.UtilsManager;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.ArrayList;
import java.util.List;

public class ConfigsManager {

    private final UniverseCore plugin;
    private FileConfiguration configsFile;

    // Colors
    private List<String> openedTags = new ArrayList<>();
    private List<String> closedTags = new ArrayList<>();

    public ConfigsManager(UniverseCore plugin) {

        this.plugin = plugin;
    }

    public void loadConfigs() {

        plugin.saveDefaultConfig();
        this.configsFile = plugin.getConfig();
        reloadConfigs();
    }

    public void reloadConfigs() {

        plugin.reloadConfig();
        this.configsFile = plugin.getConfig();

        // Colors
        openedTags.add(UtilsManager.getOpenedTag(getConfigsFile().getString("colors.yes")));
        openedTags.add(UtilsManager.getOpenedTag(getConfigsFile().getString("colors.no")));
        openedTags.add(UtilsManager.getOpenedTag(getConfigsFile().getString("colors.info")));

        closedTags.add(UtilsManager.getClosedTag(getConfigsFile().getString("colors.yes")));
        closedTags.add(UtilsManager.getClosedTag(getConfigsFile().getString("colors.no")));
        closedTags.add(UtilsManager.getClosedTag(getConfigsFile().getString("colors.info")));
    }

    public FileConfiguration getConfigsFile() { return this.configsFile; }

    public List<String> getOpenedTags() { return this.openedTags; }
    public List<String> getClosedTags() { return this.closedTags; }
}