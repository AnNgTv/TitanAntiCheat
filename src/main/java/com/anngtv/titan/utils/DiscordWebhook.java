package com.anngtv.titan.utils;

import com.anngtv.titan.TitanAntiCheat;
import org.bukkit.Bukkit;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class DiscordWebhook {

    private final String urlString;

    public DiscordWebhook(String urlString) {
        this.urlString = urlString;
    }

    public void sendEmbed(String player, String check, int vl, int ping) {
        if (urlString == null || urlString.isEmpty() || urlString.equals("YOUR_WEBHOOK_URL_HERE")) {
            return;
        }

        Bukkit.getScheduler().runTaskAsynchronously(TitanAntiCheat.getInstance(), () -> {
            try {
                URL url = new URL(urlString);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "application/json");
                connection.setDoOutput(true);

                String json = "{"
                        + "\"embeds\": [{"
                        + "\"title\": \"🛡️ Titan Anti-Cheat Alert\","
                        + "\"color\": 16711680,"
                        + "\"fields\": ["
                        + "{\"name\": \"Player\", \"value\": \"" + player + "\", \"inline\": true},"
                        + "{\"name\": \"Check\", \"value\": \"" + check + "\", \"inline\": true},"
                        + "{\"name\": \"Violation Level\", \"value\": \"" + vl + "\", \"inline\": true},"
                        + "{\"name\": \"Ping\", \"value\": \"" + ping + "ms\", \"inline\": true}"
                        + "],"
                        + "\"footer\": {\"text\": \"TitanAntiCheat v1.0.0\"},"
                        + "\"timestamp\": \"" + java.time.OffsetDateTime.now().toString() + "\""
                        + "}]"
                        + "}";

                try (OutputStream os = connection.getOutputStream()) {
                    byte[] input = json.getBytes(StandardCharsets.UTF_8);
                    os.write(input, 0, input.length);
                }

                connection.getResponseCode();
                connection.disconnect();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
