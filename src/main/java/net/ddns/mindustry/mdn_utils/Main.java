package net.ddns.mindustry.mdn_utils;

import arc.util.CommandHandler;
import mindustry.mod.Plugin;
import net.ddns.mindustry.mdn_utils.commands.Commands;
import net.ddns.mindustry.mdn_utils.commands.Configs;

public class Main extends Plugin {
    @Override
    public void init() {
        Configs.load();
        Filters.load();
    }

    @Override
    public void registerClientCommands(CommandHandler handler) {
        Commands.load(handler);
    }

    @Override
    public void registerServerCommands(CommandHandler handler) {

    }
}
