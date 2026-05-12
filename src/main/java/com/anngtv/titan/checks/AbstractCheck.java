package com.anngtv.titan.checks;

import com.anngtv.titan.TitanAntiCheat;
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
}
