package com.anngtv.titan.utils;

import com.anngtv.titan.TitanAntiCheat;
import org.bukkit.Bukkit;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public final class DiscordWebhook {
    private final TitanAntiCheat plugin;

    public DiscordWebhook(TitanAntiCheat plugin) { this.plugin = plugin; }

    public void sendEmbed(String player, String check, int vl, int ping) {
        String endpoint = plugin.getConfig().getString("discord.webhook-url", "").trim();
        if (endpoint.isEmpty() || !endpoint.startsWith("https://")) return;
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            HttpURLConnection connection = null;
            try {
                connection = (HttpURLConnection) new URL(endpoint).openConnection();
                int timeout = Math.max(1000, plugin.getConfig().getInt("discord.timeout-ms", 4000));
                connection.setConnectTimeout(timeout);
                connection.setReadTimeout(timeout);
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                connection.setDoOutput(true);
                String json = "{\"embeds\":[{\"title\":\"TitanAntiCheat Alert\",\"color\":16737792,\"fields\":["
                        + field("Player", player) + "," + field("Check", check) + ","
                        + field("Violation Level", String.valueOf(vl)) + "," + field("Ping", ping + "ms")
                        + "]}]}";
                byte[] body = json.getBytes(StandardCharsets.UTF_8);
                connection.setFixedLengthStreamingMode(body.length);
                try (OutputStream stream = connection.getOutputStream()) { stream.write(body); }
                connection.getResponseCode();
            } catch (Exception exception) {
                plugin.getLogger().warning("Could not send Discord alert: " + exception.getClass().getSimpleName());
            } finally {
                if (connection != null) connection.disconnect();
            }
        });
    }

    private String field(String name, String value) {
        return "{\"name\":\"" + escape(name) + "\",\"value\":\"" + escape(value) + "\",\"inline\":true}";
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", " ").replace("\r", " ");
    }
}