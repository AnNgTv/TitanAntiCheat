package com.anngtv.titan.manager;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.utils.DiscordWebhook;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public final class AlertManager {
    private final TitanAntiCheat plugin;
    private final DiscordWebhook webhook;

    public AlertManager(TitanAntiCheat plugin, DiscordWebhook webhook) {
        this.plugin = plugin;
        this.webhook = webhook;
    }

    public void sendAlert(Player player, String check, int vl) {
        String template = plugin.getConfig().getString("messages.alert", "&e{player} failed {check} (VL {vl})");
        String prefix = plugin.getConfig().getString("settings.alert-prefix", "&8[Titan] ");
        String message = template.replace("{player}", player.getName())
                .replace("{check}", check).replace("{vl}", String.valueOf(vl))
                .replace("{ping}", String.valueOf(player.getPing()));
        String formatted = ChatColor.translateAlternateColorCodes('&', prefix + message);
        for (Player staff : Bukkit.getOnlinePlayers()) {
            if (staff.hasPermission("titan.notify")) staff.sendMessage(formatted);
        }
        plugin.getLogger().warning(ChatColor.stripColor(formatted));
        if (plugin.getConfig().getBoolean("discord.enabled", false)) {
            webhook.sendEmbed(player.getName(), check, vl, player.getPing());
        }
    }
}