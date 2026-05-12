package com.anngtv.titan.checks.combat;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AutoClicker extends AbstractCheck {

    private final Map<UUID, Long> lastSecond = new HashMap<>();
    private final Map<UUID, Integer> clicks = new HashMap<>();

    public AutoClicker(TitanAntiCheat plugin) {
        super(plugin, "AutoClicker", "combat");
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (!isEnabled()) return;
        if (event.getAction() != Action.LEFT_CLICK_AIR && event.getAction() != Action.LEFT_CLICK_BLOCK) return;

        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();

        if (!lastSecond.containsKey(uuid) || now - lastSecond.get(uuid) > 1000) {
            lastSecond.put(uuid, now);
            clicks.put(uuid, 1);
        } else {
            int currentClicks = clicks.getOrDefault(uuid, 0) + 1;
            clicks.put(uuid, currentClicks);

            int maxCps = plugin.getConfig().getInt("checks.combat.autoclicker.max-cps", 18);
            if (currentClicks > maxCps) {
                fail(player, 1.0);
            }
        }
    }
}
