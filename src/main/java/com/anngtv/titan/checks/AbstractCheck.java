package com.anngtv.titan.checks;

import com.anngtv.titan.TitanAntiCheat;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

public abstract class AbstractCheck implements Listener {

    protected final TitanAntiCheat plugin;
    private final String name;
    private final String category;

    public AbstractCheck(TitanAntiCheat plugin, String name, String category) {
        this.plugin = plugin;
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public boolean isEnabled() {
        return plugin.getConfig().getBoolean("checks." + category + "." + name.toLowerCase() + ".enabled", true);
    }

    protected void fail(Player player, double points) {
        plugin.getViolationManager().handleViolation(player, category + "." + name.toLowerCase(), points);
    }

    protected boolean isOnGround(Player player) {
        Location loc = player.getLocation();
        for (double x = -0.3; x <= 0.3; x += 0.3) {
            for (double z = -0.3; z <= 0.3; z += 0.3) {
                Block block = loc.clone().add(x, -0.1, z).getBlock();
                if (block.getType() != Material.AIR && block.getType().isSolid()) return true;
            }
        }
        return false;
    }

    protected boolean isInLiquid(Player player) {
        Material type = player.getLocation().getBlock().getType();
        return type == Material.WATER || type == Material.STATIONARY_WATER || 
               type == Material.LAVA || type == Material.STATIONARY_LAVA;
    }

    protected boolean isNearClimbable(Player player) {
        Material type = player.getLocation().getBlock().getType();
        if (type == Material.LADDER || type == Material.VINE) return true;
        
        // Also check nearby blocks for spider
        Location loc = player.getLocation();
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                if (x == 0 && z == 0) continue;
                if (loc.clone().add(x, 0, z).getBlock().getType().isSolid()) return true;
            }
        }
        return false;
    }
}
