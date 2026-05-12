package com.anngtv.titan.checks.world;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockPlaceEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FastPlace extends AbstractCheck {

    private final Map<UUID, Long> lastPlace = new HashMap<>();

    public FastPlace(TitanAntiCheat plugin) {
        super(plugin, "FastPlace", "world");
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();

        if (lastPlace.containsKey(uuid)) {
            long delta = now - lastPlace.get(uuid);
            
            // Standard placement delay is ~200ms (5 ticks). 
            // Most clients do it in 0-50ms.
            if (delta < 150) {
                fail(player, 1.0);
            }
        }

        lastPlace.put(uuid, now);
    }
}
