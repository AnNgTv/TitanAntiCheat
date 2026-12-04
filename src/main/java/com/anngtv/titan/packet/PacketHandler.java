package com.anngtv.titan.packet;

import com.anngtv.titan.TitanAntiCheat;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class PacketHandler extends PacketAdapter {
    private final TitanAntiCheat plugin;
    private final Map<UUID, Integer> packetCounts = new HashMap<>();
    private final Map<UUID, Long> windowStarts = new HashMap<>();

    public PacketHandler(TitanAntiCheat plugin) {
        super(plugin, ListenerPriority.NORMAL, PacketType.Play.Client.FLYING);
        this.plugin = plugin;
    }

    @Override
    public void onPacketReceiving(PacketEvent event) {
        if (event.isCancelled()) return;
        Player player = event.getPlayer();
        if (player == null || player.hasPermission("titan.bypass")) return;
        UUID id = player.getUniqueId();
        long now = System.nanoTime();
        long start = windowStarts.getOrDefault(id, now);
        int count = packetCounts.getOrDefault(id, 0) + 1;
        if (now - start >= 1_000_000_000L) {
            int pps = count;
            if (plugin.getConfig().getBoolean("checks.movement.timer.enabled", false)
                    && pps > plugin.getConfig().getInt("checks.movement.timer.packets-per-second", 42)) {
                plugin.getViolationManager().handleViolation(player, "movement.timer", 1.0);
            }
            packetCounts.put(id, 0);
            windowStarts.put(id, now);
        } else {
            packetCounts.put(id, count);
            windowStarts.putIfAbsent(id, start);
        }
    }

    public void removePlayer(UUID id) {
        packetCounts.remove(id);
        windowStarts.remove(id);
    }
}