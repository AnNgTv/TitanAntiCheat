package com.anngtv.titan.checks.movement;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Timer extends AbstractCheck {

    private final Map<UUID, Long> lastMoveTime = new HashMap<>();
    private final Map<UUID, Long> averageTime = new HashMap<>();

    public Timer(TitanAntiCheat plugin) {
        super(plugin, "Timer", "movement");
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        if (!isEnabled()) return;
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();

        if (lastMoveTime.containsKey(uuid)) {
            long delta = now - lastMoveTime.get(uuid);
            
            // Expected 50ms per tick. If many packets arrive much faster, it's timer.
            if (delta < 10) {
                fail(player, 1.0);
            }
        }

        lastMoveTime.put(uuid, now);
    }
}
