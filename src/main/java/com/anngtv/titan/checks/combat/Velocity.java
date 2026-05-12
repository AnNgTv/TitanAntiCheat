package com.anngtv.titan.checks.combat;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerVelocityEvent;

public class Velocity extends AbstractCheck {

    public Velocity(TitanAntiCheat plugin) {
        super(plugin, "Velocity", "combat");
    }

    @EventHandler
    public void onVelocity(PlayerVelocityEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();
        
        // If the velocity event is cancelled or set to zero, it's suspicious
        if (event.getVelocity().length() < 0.001) {
            fail(player, 1.0);
        }
    }
}
