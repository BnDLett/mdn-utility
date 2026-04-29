package net.ddns.mindustry.mdn_utils;

import arc.ApplicationListener;
import net.ddns.mindustry.mdn_utils.commands.client.Rtv;

public class DisposeHooks implements ApplicationListener {
    public void dispose() {
        Rtv.dispose();
    }
}
