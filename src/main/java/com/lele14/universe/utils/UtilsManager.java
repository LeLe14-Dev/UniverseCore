package com.lele14.universe.utils;

import com.lele14.universe.ConfigsManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class UtilsManager {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    // Convertisseur MiniMessage (Component)

    public static Component format(@NotNull String message) {

        return MINI_MESSAGE.deserialize(message);
    }

    public static List<Component> formatList(@NotNull List<String> message) {

        List<Component> result = new ArrayList<>();

        for (String element : message) {

            result.add(MINI_MESSAGE.deserialize(element));
        }

        return result;
    }

    // Adaptateur de temps

    public static String getStringTime(long seconds) {

        if (seconds < 60) {

            return seconds + "s";

        } else if (seconds < 3600) {
            
            return seconds / 60 + "m";

        } else if (seconds < 86400) {

            return seconds / 3600 + "h";

        }
        else {

            return seconds / 86400 + "j";
        }
    }
}