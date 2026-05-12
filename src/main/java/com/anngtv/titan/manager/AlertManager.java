package com.anngtv.titan.manager;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.utils.DiscordWebhook;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class AlertManager {

    private final TitanAntiCheat plugin;
    private final DiscordWebhook webhook;

    public AlertManager(TitanAntiCheat plugin) {
        this.plugin = plugin;
        this.webhook = new DiscordWebhook(plugin.getConfig().getString("discord.webhook-url"));
    }

    public void sendAlert(Player player, String check, int vl) {
        int ping = getPing(player);
        String message = plugin.getConfig().getString("messages.alert")
                .replace("{player}", player.getName())
                .replace("{check}", check)
                .replace("{vl}", String.valueOf(vl))
                .replace("{ping}", String.valueOf(ping));

        String formatted = ChatColor.translateAlternateColorCodes('&', 
                plugin.getConfig().getString("settings.alert-prefix") + message);

        // Send to staff
        for (Player staff : Bukkit.getOnlinePlayers()) {
            if (staff.hasPermission("titan.notify")) {
                staff.sendMessage(formatted);
            }
        }

        // Send to console
        plugin.getLogger().warning(ChatColor.stripColor(formatted));

        // Send to Discord (Async)
        if (plugin.getConfig().getBoolean("discord.enabled")) {
            webhook.sendEmbed(player.getName(), check, vl, ping);
        }
    }

    private int getPing(Player player) {
        try {
            Object entityPlayer = player.getClass().getMethod("getHandle").invoke(player);
            return (int) entityPlayer.getClass().getField("ping").get(entityPlayer);
        } catch (Exception e) {
            return 0;
        }
    }
}
