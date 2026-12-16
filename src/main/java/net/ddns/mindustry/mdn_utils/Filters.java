package net.ddns.mindustry.mdn_utils;

import mindustry.Vars;

public class Filters {
    public static void load() {
        Vars.netServer.admins.addChatFilter((player, text) -> {
            if (text.startsWith("/")) {
                player.sendMessage("[scarlet]Cannot send command in team chat.");
                return null;
            }

            return text;
        });
    }
}
