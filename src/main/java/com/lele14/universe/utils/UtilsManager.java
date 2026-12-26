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

    // Convertisseur en balise MiniMessage

    public static String getOpenedTag(String color) {

        return "<" + color + ">";
    }

    public static String getClosedTag(String color) {

        return "</" + color + ">";
    }
}