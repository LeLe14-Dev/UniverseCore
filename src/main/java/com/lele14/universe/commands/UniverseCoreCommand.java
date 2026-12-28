package com.lele14.universe.commands;

import com.lele14.universe.ConfigsManager;
import com.lele14.universe.utils.UtilsManager;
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


        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {

            configsManager.reloadConfigs();
            sender.sendMessage(UtilsManager.format("<#78f09a>✔ La configuration a été rechargée !</#78f09a>"));
            return true;
        }

        if (args.length == 1 && args[0].equalsIgnoreCase("info")) {

            sender.sendMessage("§6§lUniverseCore - Informations");
            sender.sendMessage("§5§lDescription : §r§dPlugin principal du serveur.");
            sender.sendMessage("§5§lAuteur : §r§dLeLe14");
            sender.sendMessage("§5§lVersion : §r§d1.0.0");
            return true;
        }

        sender.sendMessage(UtilsManager.format("<#f22222>✘ La commande n'a pas été correctement saisie !</#f22222>"));

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        List<String> tab = List.of("reload", "info");

        if (args.length == 1) {

            List<String> currentTab = new ArrayList<>();

            for (String element : tab) {

                if (element.toLowerCase().startsWith(args[0].toLowerCase())) {

                    currentTab.add(element);
                }
            }

            return currentTab;
        }

        return List.of();
    }
}