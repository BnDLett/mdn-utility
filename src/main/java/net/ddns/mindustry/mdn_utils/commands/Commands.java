package net.ddns.mindustry.mdn_utils.commands;

import arc.util.CommandHandler;
import net.ddns.mindustry.mdn_utils.commands.client.Rtv;
import net.ddns.mindustry.mdn_utils.commands.client.Rules;
import net.ddns.mindustry.mdn_utils.commands.client.WhitelistApplication;

public class Commands {
    public static void load(CommandHandler handler) {
        WhitelistApplication.load(handler);
        Rules.load(handler);
        Rtv.load(handler);
    }
}
