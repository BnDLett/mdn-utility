package net.ddns.mindustry.mdn_utils.commands.client;

import arc.util.CommandHandler;
import mindustry.gen.Call;
import mindustry.gen.Player;
import mindustry.net.Administration;
import net.ddns.mindustry.mdn_utils.Configurations;

public class WhitelistApplication {
    static String command = "whitelist-application";
    static String description = "Provides a link to the application for this mode's whitelist server.";
    static Administration.Config config;

    public static void load(CommandHandler handler) {
        config = new Administration.Config("whitelist-application-uri", "The URI/URL for the whitelist " +
                "application for this mode.", "");

        handler.register(command, description, WhitelistApplication::callback);
    }

    private static void callback(String[] args, Player player) {
        if (!Configurations.whitelistEnabled.bool()) {
            Call.infoMessage(player.con(), "The whitelist-application command has been disabled.");
            return;
        }

        String uri = config.string();

        if (uri.isEmpty()) {
            Call.infoMessage(player.con(), "There is no URI/URL for this mode's application. This means that" +
                    " the server is either misconfigured, or there doesn't exist a whitelist version of this mode.");
            return;
        }

        Call.openURI(player.con(), uri);
    }
}
