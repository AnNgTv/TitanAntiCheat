package com.anngtv.titan.checks.movement;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;

public class Spider extends AbstractCheck {

    public Spider(TitanAntiCheat plugin) {
        super(plugin, "Spider", "movement");
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();

        if (player.getAllowFlight() || player.isInsideVehicle()) return;

        double deltaY = event.getTo().getY() - event.getFrom().getY();

        // If going up alongside a solid block without being on a ladder/vine
        if (deltaY > 0 && deltaY < 0.5 && !player.getLocation().getBlock().getType().isSolid()) {
            boolean nearWall = false;
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    if (x == 0 && z == 0) continue;
                    if (player.getLocation().clone().add(x, 0, z).getBlock().getType().isSolid()) {
                        nearWall = true;
                        break;
                    }
                }
            }

            if (nearWall && player.getLocation().getBlock().getType() != Material.LADDER && 
                player.getLocation().getBlock().getType() != Material.VINE && !player.isOnGround()) {
                fail(player, 0.5);
            }
        }
    }
}
