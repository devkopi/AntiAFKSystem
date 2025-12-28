package org.ccoding.antiafk;

import org.bukkit.plugin.java.JavaPlugin;
import org.ccoding.antiafk.listener.ActivityListener;
import org.ccoding.antiafk.listener.MovementListener;
import org.ccoding.antiafk.managers.AFKManager;
import org.ccoding.antiafk.task.AFKCheckTask;

public final class Antiafk extends JavaPlugin {

    private AFKManager afkManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        this.afkManager = new AFKManager(this);

        getServer().getPluginManager().registerEvents(
                new ActivityListener(afkManager), this
        );
        getServer().getPluginManager().registerEvents(
                new MovementListener(afkManager), this
        );

        new AFKCheckTask(this, afkManager).start();

        getLogger().info("AntiAFK Habilitado correctamente");

    }

    @Override
    public void onDisable() {
        getLogger().info("AntiAFK Deshabiliado");
    }

    public AFKManager getAfkManager() {
        return afkManager;
    }
}
