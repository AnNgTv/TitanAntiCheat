package com.anngtv.titan.manager;

import com.anngtv.titan.TitanAntiCheat;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class ViolationManager {
    private final TitanAntiCheat plugin;
    private final Map<UUID, Map<String, Double>> buffers = new HashMap<>();
    private final Map<UUID, Map<String, Integer>> levels = new HashMap<>();

    public ViolationManager(TitanAntiCheat plugin) {
        this.plugin = plugin;
        long interval = Math.max(20L, plugin.getConfig().getLong("settings.violation-decay-interval-seconds", 60L) * 20L);
        Bukkit.getScheduler().runTaskTimer(plugin, this::decay, interval, interval);
    }

    public void handleViolation(Player player, String check, double points) {
        if (!Bukkit.isPrimaryThread()) {
            Bukkit.getScheduler().runTask(plugin, () -> handleViolation(player, check, points));
            return;
        }
        UUID id = player.getUniqueId();
        Map<String, Double> playerBuffers = buffers.computeIfAbsent(id, ignored -> new HashMap<>());
        Map<String, Integer> playerLevels = levels.computeIfAbsent(id, ignored -> new HashMap<>());
        double next = playerBuffers.getOrDefault(check, 0.0) + Math.max(0.0, points);
        double threshold = Math.max(1.0, plugin.getConfig().getDouble("checks." + check + ".threshold", 5.0));
        if (next >= threshold) {
            int vl = playerLevels.getOrDefault(check, 0) + 1;
            playerLevels.put(check, vl);
            playerBuffers.put(check, 0.0);
            plugin.getAlertManager().sendAlert(player, check, vl);
        } else {
            playerBuffers.put(check, next);
        }
    }

    private void decay() {
        double amount = Math.max(0.0, plugin.getConfig().getDouble("settings.buffer-decay", 0.15));
        buffers.values().forEach(map -> map.replaceAll((key, value) -> Math.max(0.0, value - amount)));
        buffers.values().forEach(map -> map.entrySet().removeIf(entry -> entry.getValue() <= 0.0));
        buffers.entrySet().removeIf(entry -> entry.getValue().isEmpty());
    }

    public int getVL(Player player, String check) {
        return levels.getOrDefault(player.getUniqueId(), Collections.emptyMap()).getOrDefault(check, 0);
    }

    public Map<String, Integer> getAllVLs(Player player) {
        return Collections.unmodifiableMap(new HashMap<>(levels.getOrDefault(player.getUniqueId(), Collections.emptyMap())));
    }

    public void removePlayerData(UUID uuid) {
        buffers.remove(uuid);
        levels.remove(uuid);
    }

    public void clear() {
        buffers.clear();
        levels.clear();
    }
}