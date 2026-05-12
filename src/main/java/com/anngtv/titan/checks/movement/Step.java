package com.anngtv.titan.checks.movement;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;

public class Step extends AbstractCheck {

    public Step(TitanAntiCheat plugin) {
        super(plugin, "Step", "movement");
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();

        double deltaY = event.getTo().getY() - event.getFrom().getY();

        // Normal step height is 0.5 (slabs/stairs are 0.5). 
        // If a player goes up > 0.6 without a jump or potion effect, it's step.
        if (deltaY > 0.6001 && !player.isFlying()) {
            fail(player, 1.0);
        }
    }
}
