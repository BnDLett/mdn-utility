package net.ddns.mindustry.mdn_utils.commands.client;

import arc.ApplicationListener;
import arc.Events;
import arc.util.CommandHandler;
import arc.util.Log;
import mindustry.game.EventType;
import mindustry.game.Team;
import mindustry.gen.Call;
import mindustry.gen.Groups;
import mindustry.gen.Player;

import java.util.HashSet;
import java.util.concurrent.*;

import static net.ddns.mindustry.mdn_utils.commands.Configs.rtvEnabled;
import static net.ddns.mindustry.mdn_utils.commands.Configs.rtvTimeout;

public class Rtv {
    static String command = "rtv";
    static String description = "Rock the vote — vote to change the map.";
    static String parameters = "[y/n]";
    static HashSet<String> yays = new HashSet<>();
    static HashSet<String> nays = new HashSet<>();
    static Player starter = null;
    static ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
    static Future<Integer> timeoutFuture;

    public static void load(CommandHandler handler) {
        handler.register(command, parameters, description, Rtv::callback);
    }

    public static void callback(String[] args, Player player) {
        if (!rtvEnabled.bool()) {
            player.sendMessage("[scarlet]Rock the vote is disabled for this server!");
            return;
        }

        if (args.length == 0) {
            start(player);
            return;
        }

        if (starter == null) {
            player.sendMessage("[scarlet]A vote is not running! [gray]Run /rtv without any parameters to start one.");
            return;
        }

        // could this be smaller? yes. do I care? no.
        String vote = args[0].toLowerCase().strip();
        if (vote.equals("yes") || vote.equals("y")) {
            if (nays.contains(player.uuid())) {
                yays.add(player.uuid());
                nays.remove(player.uuid());
                player.sendMessage("[green]Changed your vote from nay to yay.");
            } else if (yays.contains(player.uuid())) {
                player.sendMessage("[scarlet]You've already voted! [gray](You can change your vote by running the " +
                        "command again with your changed vote.)");
                return;
            }

            yays.add(player.uuid());
        } else if (vote.equals("nay") || vote.equals("n")) {
            if (yays.contains(player.uuid())) {
                nays.add(player.uuid());
                yays.remove(player.uuid());
                player.sendMessage("[green]Changed your vote from yay to nay.");
            } else if (yays.contains(player.uuid())) {
                player.sendMessage("[scarlet]You've already voted! [gray](You can change your vote by running the " +
                        "command again with your changed vote.)");
                return;
            }

            nays.add(player.uuid());
        } else {
            player.sendMessage("[scarlet]Invalid parameter![gray] Valid parameters are: yes/y and no/n.");
            return;
        }

        int necessaryYays = (Groups.player.size() / 2) + 1;
        cullMissing();

        player.sendMessage("[green]Vote casted!");
        Call.sendMessage(String.format("Yays: [accent]%d\n[]Nays: [accent]%d", yays.size(), nays.size()));
        Call.sendMessage(String.format("Yays necessary: %d", necessaryYays));

        checkVote(necessaryYays);
    }

    static void cullMissing() {
        yays.removeIf(uuid -> Groups.player.find(p -> p.uuid().equals(uuid)) == null);
        nays.removeIf(uuid -> Groups.player.find(p -> p.uuid().equals(uuid)) == null);
    }

    static void start(Player player) {
        if (starter != null) {
            player.sendMessage("[scarlet]There's already a vote running!");
            return;
        }

        starter = player;
        Call.sendMessage("[accent]ROCK THE VOTE!! Vote yay for the map to be changed or vote nay to stay on the current " +
                "map. [gray]You can vote via the /rtv [y/n] command.");
        yays.add(player.uuid());
        timeoutFuture = executor.schedule(Rtv::timeout, rtvTimeout.num(), TimeUnit.SECONDS);

        int necessaryYays = (Groups.player.size() / 2) + 1;
        checkVote(necessaryYays); // they may be the only player in the server.
    }

    static void checkVote(int necessaryYays) {
        if (yays.size() >= necessaryYays) {
            Events.fire(new EventType.GameOverEvent(Team.derelict));
            reset();
        }
    }

    static void reset() {
        starter = null;
        yays.clear();
        nays.clear();

        if (timeoutFuture != null) {
            timeoutFuture.cancel(true);
        }
    }

    static Integer timeout() {
        reset();
        Call.sendMessage("Rock the vote timed out.");
        return 0;
    }

    public static void dispose() {
        executor.shutdownNow();
    }
}
