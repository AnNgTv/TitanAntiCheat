package com.anngtv.titan.checks.combat;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.GameMode;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Reach extends AbstractCheck {

    public Reach(TitanAntiCheat plugin) {
        super(plugin, "Reach", "combat");
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!isEnabled()) return;
        if (!(event.getDamager() instanceof Player)) return;

        Player player = (Player) event.getDamager();
        if (player.getGameMode() == GameMode.CREATIVE) return;
        
        Entity target = event.getEntity();

        // Use eye location to target location distance
        double distance = player.getEyeLocation().distance(target.getLocation());
        
        // Very basic hitbox approximation
        double maxReach = plugin.getConfig().getDouble("checks.combat.reach.max-distance", 3.1);
        
        // Add a buffer for movement/ping
        double threshold = maxReach + 1.2; // 1.2 is a generous buffer for 1.12.2 survival

        if (distance > threshold) {
            fail(player, distance - maxReach);
        }
    }
}
