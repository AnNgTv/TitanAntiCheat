package com.anngtv.titan.listeners;

import com.anngtv.titan.TitanAntiCheat;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public final class PlayerListener implements Listener {
    private final TitanAntiCheat plugin;
    public PlayerListener(TitanAntiCheat plugin) { this.plugin = plugin; }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        plugin.getViolationManager().removePlayerData(event.getPlayer().getUniqueId());
        if (plugin.getPacketHandler() != null) plugin.getPacketHandler().removePlayer(event.getPlayer().getUniqueId());
    }
}