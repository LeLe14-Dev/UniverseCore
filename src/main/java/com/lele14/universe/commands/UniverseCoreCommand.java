package com.lele14.universe.commands;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.utils.UtilsManager;
import jdk.jshell.execution.Util;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class UniverseCoreCommand implements CommandExecutor, TabCompleter {

    private final ConfigsManager configsManager;

    public UniverseCoreCommand(ConfigsManager configsManager) {

        this.configsManager = configsManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        List<String> openedTags = configsManager.getOpenedTags();
        List<String> closedTags = configsManager.getClosedTags();


        if (args[0].equalsIgnoreCase("reload") && args.length == 1) {

            configsManager.reloadConfigs();
            sender.sendMessage(UtilsManager.format(openedTags.getFirst() + "✔ La configuration a été rechargée !" + closedTags.getFirst()));
            return true;
        }

        sender.sendMessage(UtilsManager.format(openedTags.get(1) + "✘ La commande n'a pas été correctement saisie !" + closedTags.get(1)));

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        List<String> tab = List.of("reload");

        if (args.length == 1) {

            List<String> currentTab = new ArrayList<>();

            for (String element : tab) {

                if (element.toLowerCase().startsWith(args[0])) {

                    currentTab.add(element);
                }
            }

            return currentTab;
        }

        return List.of();
    }
}