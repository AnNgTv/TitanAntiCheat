package com.anngtv.titan.checks.movement;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;

public class NoFall extends AbstractCheck {

    public NoFall(TitanAntiCheat plugin) {
        super(plugin, "NoFall", "movement");
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();

        if (player.getAllowFlight() || player.isInsideVehicle()) return;

        // If client says it's on ground but there's air below and they are falling
        if (event.getTo().getY() < event.getFrom().getY() && player.isOnGround()) {
            if (player.getLocation().clone().subtract(0, 0.1, 0).getBlock().getType() == Material.AIR) {
                fail(player, 1.0);
            }
        }
    }
}
