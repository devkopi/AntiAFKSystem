package org.ccoding.antiafk.task;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.ccoding.antiafk.managers.AFKManager;

// Una sola tarea global, para evitar el lag.
public class AFKCheckTask {

    private final JavaPlugin plugin;
    private final AFKManager afkManager;

    public AFKCheckTask(JavaPlugin plugin, AFKManager afkManager) {
        this.plugin = plugin;
        this.afkManager = afkManager;
    }

    public void start() {
        long interval = plugin.getConfig().getLong("afk.check-interval") * 20L;

        new BukkitRunnable() {
            @Override
            public void run() {

                String kickMessage = plugin.getConfig().getString(
                        "afk.kick-message", "<red>Has sido expulsado por estar AFK</red>"
                );

                for (Player player : Bukkit.getOnlinePlayers()) {
                    if (afkManager.isAFK(player)) {
                        player.kick(Component.text(kickMessage));
                    }
                }
            }
        }.runTaskTimer(plugin, interval, interval);
    }
}
