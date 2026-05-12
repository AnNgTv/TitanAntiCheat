package com.anngtv.titan.manager;

import com.anngtv.titan.TitanAntiCheat;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ViolationManager {

    private final TitanAntiCheat plugin;
    private final Map<UUID, Map<String, Double>> playerBuffers = new HashMap<>();
    private final Map<UUID, Map<String, Integer>> playerVL = new HashMap<>();

    public ViolationManager(TitanAntiCheat plugin) {
        this.plugin = plugin;
    }

    public void handleViolation(Player player, String check, double points) {
        UUID uuid = player.getUniqueId();
        
        playerBuffers.computeIfAbsent(uuid, k -> new HashMap<>());
        playerVL.computeIfAbsent(uuid, k -> new HashMap<>());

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

    public int getVL(Player player, String check) {
        return playerVL.getOrDefault(player.getUniqueId(), new HashMap<>()).getOrDefault(check, 0);
    }
}
