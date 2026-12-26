package com.lele14.universe.commands;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.utils.UtilsManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class UniverseCoreCommand implements CommandExecutor {

    private final ConfigsManager configsManager;

    public UniverseCoreCommand(ConfigsManager configsManager) {

        this.configsManager = configsManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {


        if (args[0].equalsIgnoreCase("reload") && args.length == 1) {

            configsManager.reloadConfigs();
            sender.sendMessage(UtilsManager.format(""));

        }


        return true;
    }
}
