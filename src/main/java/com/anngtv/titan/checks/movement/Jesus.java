package com.anngtv.titan.checks.movement;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;

public final class Jesus extends AbstractCheck {
    public Jesus(TitanAntiCheat plugin) {
        super(plugin, "Jesus", "movement");
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();
        if (player.hasPermission("titan.bypass") || player.getAllowFlight()
                || player.isInsideVehicle() || player.isFlying() || player.isSwimming()) return;

        Material below = player.getLocation().clone().subtract(0, 0.08, 0).getBlock().getType();
        Material inside = player.getLocation().getBlock().getType();
        boolean liquidBelow = below == Material.WATER || below == Material.LAVA;
        if (liquidBelow && inside == Material.AIR
                && Math.abs(player.getVelocity().getY()) < 0.1) {
            fail(player, 0.5);
        }
    }
}