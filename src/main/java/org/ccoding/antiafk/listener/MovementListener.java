package org.ccoding.antiafk.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.ccoding.antiafk.managers.AFKManager;

// Detecta movimiento real + rotación (anti-macros AFK)
public class MovementListener implements Listener{

    private final AFKManager afkManager;

    public MovementListener(AFKManager afkManager) {
        this.afkManager = afkManager;
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {

        if (event.getFrom().getBlockX() != event.getTo().getBlockX()
                || event.getFrom().getBlockY() != event.getTo().getBlockY()
                || event.getFrom().getBlockZ() != event.getTo().getBlockZ()
                || event.getFrom().getYaw() != event.getTo().getYaw()
                || event.getFrom().getPitch() != event.getTo().getPitch()) {

            afkManager.updateActivity(event.getPlayer());
        }
    }
}
