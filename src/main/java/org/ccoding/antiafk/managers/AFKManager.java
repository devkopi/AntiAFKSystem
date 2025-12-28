package org.ccoding.antiafk.managers;

import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class AFKManager {

    private final JavaPlugin plugin;
    private final Map<UUID, Long> lastActivity;

    public AFKManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.lastActivity = new ConcurrentHashMap<>();
    }

    public void updateActivity(Player player) {
        lastActivity.put(player.getUniqueId(), System.currentTimeMillis());
    }

    public boolean isAFK(Player player) {
        if (player.hasPermission("antiafk.bypass")) return false;

        long afkTimeMillis = plugin.getConfig().getLong("afk.time") * 1000L;
        long last = lastActivity.getOrDefault(
                player.getUniqueId(), System.currentTimeMillis()
        );

        return (System.currentTimeMillis() - last) >= afkTimeMillis;
    }

    public void remove(Player player) {
        lastActivity.remove(player.getUniqueId());
    }
}
