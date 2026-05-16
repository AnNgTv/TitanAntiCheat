package com.anngtv.titan.checks.movement;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;

public class Fly extends AbstractCheck {

    public Fly(TitanAntiCheat plugin) {
        super(plugin, "Fly", "movement");
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();

        if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR || player.getAllowFlight()) {
            return;
        }

        Location from = event.getFrom();
        Location to = event.getTo();

        if (from.getY() == to.getY()) return;

        double deltaY = to.getY() - from.getY();

        // Simple check: If moving up without blocks below
        if (deltaY > 0 && !isOnGround(player) && !isNearClimbable(player)) {
            // Hover check or ascending without momentum
            if (deltaY < 0.001) {
                fail(player, 1.0);
            } else if (deltaY > 0.5) {
                // High vertical jump check
                fail(player, 0.5);
            }
        }
    }
}
