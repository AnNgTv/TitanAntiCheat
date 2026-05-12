package com.anngtv.titan.checks.combat;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.util.Vector;

public class KillAura extends AbstractCheck {

    public KillAura(TitanAntiCheat plugin) {
        super(plugin, "KillAura", "combat");
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!isEnabled()) return;
        if (!(event.getDamager() instanceof Player)) return;

        Player player = (Player) event.getDamager();
        Entity target = event.getEntity();

        // Rotation check: Is the player looking at the target?
        Vector direction = player.getLocation().getDirection();
        Vector between = target.getLocation().toVector().subtract(player.getLocation().toVector());
        
        double angle = direction.angle(between);
        
        // angle is in radians. 0.5 rad is ~28 degrees. 
        // KillAura often hits without looking directly.
        if (angle > 0.8) {
            fail(player, 1.0);
        }
    }
}
