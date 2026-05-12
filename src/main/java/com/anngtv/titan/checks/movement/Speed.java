package com.anngtv.titan.checks.movement;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;

public class Speed extends AbstractCheck {

    public Speed(TitanAntiCheat plugin) {
        super(plugin, "Speed", "movement");
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();

        if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR || player.getAllowFlight() || player.isInsideVehicle()) {
            return;
        }

        Location from = event.getFrom();
        Location to = event.getTo();

        double deltaX = to.getX() - from.getX();
        double deltaZ = to.getZ() - from.getZ();
        double horizontalDistance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);

        double maxSpeed = 0.35; // Base sprinting speed roughly

        // Simple speed buff detection (e.g. ice, potions would need more complex math)
        if (player.getLocation().clone().subtract(0, 0.1, 0).getBlock().getType() == Material.ICE || 
            player.getLocation().clone().subtract(0, 0.1, 0).getBlock().getType() == Material.PACKED_ICE) {
            maxSpeed = 0.7;
        }

        if (horizontalDistance > maxSpeed) {
            fail(player, horizontalDistance - maxSpeed);
        }
    }
}
