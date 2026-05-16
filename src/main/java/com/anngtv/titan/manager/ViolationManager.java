package com.anngtv.titan.manager;

import com.anngtv.titan.TitanAntiCheat;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ViolationManager {

    private final TitanAntiCheat plugin;
    private final Map<UUID, Map<String, Double>> playerBuffers = new ConcurrentHashMap<>();
    private final Map<UUID, Map<String, Integer>> playerVL = new ConcurrentHashMap<>();

    public ViolationManager(TitanAntiCheat plugin) {
        this.plugin = plugin;
        startDecayTask();
    }

    public void handleViolation(Player player, String check, double points) {
        UUID uuid = player.getUniqueId();
        
        playerBuffers.computeIfAbsent(uuid, k -> new ConcurrentHashMap<>());
        playerVL.computeIfAbsent(uuid, k -> new ConcurrentHashMap<>());

        double currentBuffer = playerBuffers.get(uuid).getOrDefault(check, 0.0);
        currentBuffer += points;

        double threshold = plugin.getConfig().getDouble("checks." + check + ".threshold", 5.0);

        if (currentBuffer >= threshold) {
            int currentVL = playerVL.get(uuid).getOrDefault(check, 0);
            currentVL++;
            playerVL.get(uuid).put(check, currentVL);
            
            // Trigger alert
            plugin.getAlertManager().sendAlert(player, check, currentVL);
            
            // Reset buffer slightly or keep it based on design
            playerBuffers.get(uuid).put(check, 0.0);
        } else {
            playerBuffers.get(uuid).put(check, currentBuffer);
        }
    }

    private void startDecayTask() {
        Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, () -> {
            double decay = plugin.getConfig().getDouble("settings.buffer-decay", 0.05);
            
            playerBuffers.forEach((uuid, checks) -> {
                checks.forEach((check, value) -> {
                    if (value > 0) {
                        double newValue = Math.max(0, value - decay);
                        if (newValue == 0) {
                            checks.remove(check);
                        } else {
                            checks.put(check, newValue);
                        }
                    }
                });
                if (checks.isEmpty()) playerBuffers.remove(uuid);
            });

            // Occasionally decay VL too?
            if (!Bukkit.getWorlds().isEmpty() && Bukkit.getWorlds().get(0).getFullTime() % 1200 == 0) { // Every minute roughly
                playerVL.forEach((uuid, checks) -> {
                    checks.forEach((check, value) -> {
                        if (value > 0) {
                            int newValue = value - 1;
                            if (newValue == 0) {
                                checks.remove(check);
                            } else {
                                checks.put(check, newValue);
                            }
                        }
                    });
                    if (checks.isEmpty()) playerVL.remove(uuid);
                });
            }
        }, 20L, 20L); // Every second
    }

    public void removePlayerData(UUID uuid) {
        playerBuffers.remove(uuid);
        playerVL.remove(uuid);
    }

    public int getVL(Player player, String check) {
        return playerVL.getOrDefault(player.getUniqueId(), new HashMap<>()).getOrDefault(check, 0);
    }

    public Map<String, Integer> getAllVLs(Player player) {
        return playerVL.getOrDefault(player.getUniqueId(), new HashMap<>());
    }
}
