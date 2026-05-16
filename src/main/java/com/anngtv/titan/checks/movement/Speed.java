package com.anngtv.titan.checks.movement;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.potion.PotionEffectType;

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

        double maxSpeed = player.isSprinting() ? 0.285 : 0.22; // Default walk/sprit speeds
        
        // Account for Speed Potion
        if (player.hasPotionEffect(PotionEffectType.SPEED)) {
            int level = 0;
            // Get level (amplifier starts at 0)
            level = player.getPotionEffect(PotionEffectType.SPEED).getAmplifier() + 1;
            maxSpeed *= (1.0 + 0.2 * level);
        }

        // Account for Jump Boost (increases air speed slightly)
        if (!player.isOnGround()) {
            maxSpeed += 0.05;
        }

        // Simple speed buff detection (e.g. ice)
        Material blockBelow = player.getLocation().clone().subtract(0, 0.1, 0).getBlock().getType();
        if (blockBelow == Material.ICE || blockBelow == Material.PACKED_ICE || blockBelow.name().contains("FROSTED_ICE")) {
            maxSpeed *= 1.5;
        }

        // Add a small buffer for network jitter/latency
        double threshold = maxSpeed + 0.1;

        if (horizontalDistance > threshold) {
            fail(player, horizontalDistance - maxSpeed);
        }
    }
}
