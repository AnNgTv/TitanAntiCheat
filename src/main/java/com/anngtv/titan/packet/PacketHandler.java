package com.anngtv.titan.packet;

import com.anngtv.titan.TitanAntiCheat;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class PacketHandler extends PacketAdapter {
    private final TitanAntiCheat plugin;
    private final ConcurrentMap<UUID, PacketWindow> windows = new ConcurrentHashMap<>();

    public PacketHandler(TitanAntiCheat plugin) {
        super(plugin, ListenerPriority.NORMAL,
                PacketType.Play.Client.FLYING,
                PacketType.Play.Client.POSITION,
                PacketType.Play.Client.POSITION_LOOK,
                PacketType.Play.Client.LOOK);
        this.plugin = plugin;
    }

    @Override
    public void onPacketReceiving(PacketEvent event) {
        Player player = event.getPlayer();
        if (player == null) return;
        UUID id = player.getUniqueId();
        long now = System.nanoTime();
        PacketWindow window = windows.computeIfAbsent(id, ignored -> new PacketWindow(now));
        int sample = -1;
        synchronized (window) {
            window.count++;
            if (now - window.startedAt >= 1_000_000_000L) {
                sample = window.count;
                window.count = 0;
                window.startedAt = now;
            }
        }
        if (sample < 0) return;

        final int packetsPerSecond = sample;
        Bukkit.getScheduler().runTask(plugin, () -> {
            if (!player.isOnline() || player.hasPermission("titan.bypass")) return;
            if (plugin.getConfig().getBoolean("checks.movement.timer.enabled", false)
                    && packetsPerSecond > plugin.getConfig().getInt("checks.movement.timer.packets-per-second", 42)) {
                plugin.getViolationManager().handleViolation(player, "movement.timer", 1.0);
            }
        });
    }

    public void removePlayer(UUID id) {
        windows.remove(id);
    }

    private static final class PacketWindow {
        private long startedAt;
        private int count;
        private PacketWindow(long startedAt) { this.startedAt = startedAt; }
    }
}