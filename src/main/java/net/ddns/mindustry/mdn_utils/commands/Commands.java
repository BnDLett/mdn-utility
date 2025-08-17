package net.ddns.mindustry.mdn_utils.commands;

import arc.util.CommandHandler;
import net.ddns.mindustry.mdn_utils.commands.client.WhitelistApplication;

public class Commands {
    public static void load(CommandHandler handler) {
        WhitelistApplication.load(handler);
    }
}
