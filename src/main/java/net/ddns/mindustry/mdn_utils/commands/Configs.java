package net.ddns.mindustry.mdn_utils.commands;

import mindustry.net.Administration;

public class Configs {
    public static Administration.Config rtvEnabled;
    public static Administration.Config rtvTimeout;

    public static void load() {
        rtvEnabled = new Administration.Config("rtv-enabled", "Whether rock the vote is enabled.", true);
        rtvTimeout = new Administration.Config("rtv-timeout", "The timeout for RTV in seconds.", 120);
    }
}
