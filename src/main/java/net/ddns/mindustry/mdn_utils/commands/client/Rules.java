package net.ddns.mindustry.mdn_utils.commands.client;

import arc.util.CommandHandler;
import mindustry.gen.Call;
import mindustry.gen.Player;

public class Rules {
    static String command = "rules";
    static String description = "The rules for the server network.";
    static String rules =
            "[#DCDCDC]Welcome to [orange]mindustry.ddns.net[]! Keep in mind that this is only a [white]summary[] of" +
                " the actual rules. \n" +
            "-------------------[][]\n" +
            "[sky]1.[#DCDCDC] No griefing, harassment, or being disrespectful. \n" +
            "[sky]2.[lightgray] Do not attempt to lag or crash the server or players.\n" +
            "[sky]3.[#DCDCDC] Do not share or communicate in any form unsafe or unknown links, IP addresses, or domains. \n" +
            "[sky]4.[lightgray] Do not build or communicate any mature/adult/NSFW content or any content that can trigger epilepsy.\n" +
            "[sky]5.[#DCDCDC] No self promotion, and do not spam. \n" +
            "[sky]6.[lightgray] Avoid non-consensual impersonation of other users and staff.";

    public static void load(CommandHandler handler) {
        handler.register(command, description, Rules::callback);
    }

    public static void callback(String[] args, Player player) {
        Call.infoMessage(player.con(), rules);
    }
}
