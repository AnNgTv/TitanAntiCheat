package com.anngtv.titan.checks.world;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Nuker extends AbstractCheck {

    private final Map<UUID, Integer> breaksPerTick = new HashMap<>();
    private final Map<UUID, Long> lastTick = new HashMap<>();

    public Nuker(TitanAntiCheat plugin) {
        super(plugin, "Nuker", "world");
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        long currentTick = plugin.getServer().getWorlds().get(0).getFullTime();

        if (lastTick.getOrDefault(uuid, 0L) != currentTick) {
            breaksPerTick.put(uuid, 0);
            lastTick.put(uuid, currentTick);
        }

        int breaks = breaksPerTick.getOrDefault(uuid, 0) + 1;
        breaksPerTick.put(uuid, breaks);

        // Breaking more than 2 blocks in a single tick is nuker/fastbreak
        if (breaks > 2) {
            fail(player, 1.0);
        }
    }
}
