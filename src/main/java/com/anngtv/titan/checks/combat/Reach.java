package com.anngtv.titan.checks.combat;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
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
        Entity target = event.getEntity();

        double distance = player.getEyeLocation().distance(target.getLocation());
        double maxReach = plugin.getConfig().getDouble("checks.combat.reach.max-distance", 3.1);

        // Add small buffer for movement/latency
        if (distance > maxReach + 0.5) {
            fail(player, distance - maxReach);
        }
    }
}
