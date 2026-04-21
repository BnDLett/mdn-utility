package net.ddns.mindustry.mdn_utils;

import mindustry.net.Administration;

public class Configurations {
    public static Administration.Config whitelistEnabled;

    public static void init() {
        whitelistEnabled = new Administration.Config("whitelist-enabled", "Whether the " +
                "whitelist-application command is enabled.", false);
    }
}
