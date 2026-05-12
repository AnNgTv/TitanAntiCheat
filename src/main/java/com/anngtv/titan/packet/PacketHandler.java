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

public class PacketHandler extends PacketAdapter {

    private final Map<UUID, Integer> packetCount = new HashMap<>();
    private final Map<UUID, Long> lastReset = new HashMap<>();

    public PacketHandler(TitanAntiCheat plugin) {
        super(plugin, ListenerPriority.NORMAL, PacketType.Play.Client.FLYING, PacketType.Play.Client.POSITION, PacketType.Play.Client.POSITION_LOOK, PacketType.Play.Client.LOOK);
    }

    @Override
    public void onPacketReceiving(PacketEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();

        if (!lastReset.containsKey(uuid) || now - lastReset.get(uuid) > 1000) {
            int count = packetCount.getOrDefault(uuid, 0);
            
            // Standard is 20 packets per second. If > 25, it's Timer or Blink release.
            if (count > 25) {
                TitanAntiCheat.getInstance().getViolationManager().handleViolation(player, "movement.timer", 1.0);
            }
            
            packetCount.put(uuid, 0);
            lastReset.put(uuid, now);
        }

        packetCount.put(uuid, packetCount.getOrDefault(uuid, 0) + 1);
    }
}
