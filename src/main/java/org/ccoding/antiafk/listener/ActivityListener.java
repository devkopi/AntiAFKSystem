package org.ccoding.antiafk.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.*;
import org.ccoding.antiafk.managers.AFKManager;
import io.papermc.paper.event.player.AsyncChatEvent;

// Acciones que cuentan como actividad
public class ActivityListener implements Listener {

    private final AFKManager afkManager;

    public ActivityListener(AFKManager afkManager) {
        this.afkManager = afkManager;
    }

    @EventHandler
    public void onChat(AsyncChatEvent event) {
        afkManager.updateActivity(event.getPlayer());
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        afkManager.updateActivity(event.getPlayer());
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        afkManager.updateActivity(event.getPlayer());
    }

    @EventHandler
    public void onInventory(InventoryClickEvent event) {
        if (event.getWhoClicked() instanceof org.bukkit.entity.Player player) {
            afkManager.updateActivity(player);
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        afkManager.updateActivity(event.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        afkManager.remove(event.getPlayer());
    }
}
