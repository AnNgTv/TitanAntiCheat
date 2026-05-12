package com.anngtv.titan.checks.movement;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;

public class Jesus extends AbstractCheck {

    public Jesus(TitanAntiCheat plugin) {
        super(plugin, "Jesus", "movement");
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();
        
        if (player.getAllowFlight() || player.isInsideVehicle()) return;

        Material standingOn = player.getLocation().clone().subtract(0, 0.01, 0).getBlock().getType();
        Material inside = player.getLocation().getBlock().getType();

        // Standing on water/lava surface without being submerged
        if ((standingOn == Material.WATER || standingOn == Material.STATIONARY_WATER || 
             standingOn == Material.LAVA || standingOn == Material.STATIONARY_LAVA) && 
             inside == Material.AIR && player.getVelocity().getY() < 0.1 && player.getVelocity().getY() > -0.1) {
            
            fail(player, 1.0);
        }
    }
}
