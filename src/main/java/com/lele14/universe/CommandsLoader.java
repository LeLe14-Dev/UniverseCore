package com.lele14.universe;

import com.lele14.universe.commands.UniverseCoreCommand;

public class CommandsLoader {

    private final UniverseCore plugin;

    public CommandsLoader(UniverseCore plugin) {

        this.plugin = plugin;
    }

    public void registerAllCommands() {

        plugin.getCommand("universecore").setExecutor(new UniverseCoreCommand(plugin.getConfigsManager()));
        plugin.getCommand("universecore").setTabCompleter(new UniverseCoreCommand(plugin.getConfigsManager()));

    }
}