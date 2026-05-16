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
            if (isNearClimbable(player) && player.getLocation().getBlock().getType() != Material.LADDER && 
                player.getLocation().getBlock().getType() != Material.VINE && !isOnGround(player)) {
                fail(player, 0.5);
            }
        }
    }
}
