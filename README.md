# TitanAntiCheat 🛡️

**TitanAntiCheat** is a professional, packet-based anti-cheat solution for Spigot/Paper servers, designed to detect and prevent common cheats using efficient packet analysis and heuristic checks.

## ✨ Features

TitanAntiCheat monitors player behavior across three main categories:

### 🏃 Movement
- **Fly**: Detects hovering and flying without permission.
- **Speed**: Prevents unnatural movement speeds.
- **Jesus**: Detects walking on water or lava.
- **Step**: Prevents stepping up blocks instantly.
- **NoFall**: Blocks clients from spoofing ground state to avoid fall damage.
- **Spider**: Detects climbing walls like a spider.
- **Timer**: Detects game speed manipulation (via ProtocolLib).

### ⚔️ Combat
- **KillAura**: Detects unnatural attack angles.
- **Reach**: Prevents hitting entities beyond the survival reach (3.0 blocks).
- **Velocity**: Detects "Anti-Knockback" by monitoring velocity updates.
- **AutoClicker**: Monitors Clicks Per Second (CPS) to detect automated clicking.

### 🌍 World
- **FastPlace**: Prevents placing blocks faster than humanly possible.
- **Nuker**: Detects breaking multiple blocks in a single tick.

## 🚀 Installation

1. Download the latest `TitanAntiCheat.jar` from the [Releases](https://github.com/AnNgTv/TitanAntiCheat/releases) page.
2. Ensure you have **ProtocolLib** installed on your server.
3. Place `TitanAntiCheat.jar` into your server's `plugins` folder.
4. Restart your server.

## ⚙️ Configuration

The `config.yml` allows you to toggle checks, adjust thresholds, and configure Discord Webhook alerts.

```yaml
# Discord Webhook Alerts
discord:
  enabled: true
  webhook-url: "YOUR_WEBHOOK_URL"

# Main Settings
settings:
  alert-prefix: "&8[&6Titan&8] &r"
  violation-threshold: 5
```

## 📜 Commands & Permissions

- `/titan reload`: Reloads the plugin configuration.
- `titan.admin`: Permission to use admin commands.
- `titan.notify`: Permission to receive in-game alerts.

## 🛠️ Requirements
- **Minecraft Version**: 1.8.8 - 1.21+
- **Dependency**: [ProtocolLib](https://www.spigotmc.org/resources/protocollib.1997/)

---
Developed with ❤️ by **AnNgTv**

## Community & Support

Need help, report a bug, or discuss this project? Join the [AnNgTv Community on Discord](https://discord.gg/5KvDH4UJcZ).
