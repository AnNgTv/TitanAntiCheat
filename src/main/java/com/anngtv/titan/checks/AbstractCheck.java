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

    protected AbstractCheck(TitanAntiCheat plugin, String name, String category) {
        this.plugin = plugin;
        this.name = name;
        this.category = category;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }

    public boolean isEnabled() {
        return plugin.getConfig().getBoolean("checks." + category + "." + name.toLowerCase() + ".enabled", false);
    }

    protected void fail(Player player, double points) {
        if (player == null || player.hasPermission("titan.bypass") || points <= 0) return;
        plugin.getViolationManager().handleViolation(player, category + "." + name.toLowerCase(), points);
    }

    protected boolean isOnGround(Player player) {
        Location loc = player.getLocation();
        for (double x : new double[]{-0.25, 0.0, 0.25}) {
            for (double z : new double[]{-0.25, 0.0, 0.25}) {
                Block block = loc.clone().add(x, -0.08, z).getBlock();
                if (block.getType().isSolid()) return true;
            }
        }
        return player.isOnGround();
    }

    protected boolean isInLiquid(Player player) {
        Material type = player.getLocation().getBlock().getType();
        return type == Material.WATER || type == Material.LAVA;
    }

    protected boolean isNearClimbable(Player player) {
        Material type = player.getLocation().getBlock().getType();
        if (type == Material.LADDER || type == Material.VINE || type.name().contains("SCAFFOLD")) return true;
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