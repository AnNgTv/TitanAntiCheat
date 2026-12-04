# TitanAntiCheat

Lightweight, heuristic anti-cheat plugin for **Paper 1.20.6** (Java 21).

## Requirements
- Paper 1.20.6
- Java 21
- ProtocolLib 5.3.0

## Installation
1. Install ProtocolLib on the server.
2. Put `TitanAntiCheat-1.1.0.jar` in `plugins/`.
3. Start the server and edit `plugins/TitanAntiCheat/config.yml`.

## Commands
- `/titan` - show help
- `/titan reload` - reload configuration
- `/titan info <player>` - view violation levels
- `/titan reset <player>` - clear violation data

## Permissions
- `titan.admin` - administer the plugin
- `titan.notify` - receive alerts
- `titan.bypass` - bypass checks

## Checks
Movement, combat, and world checks can be enabled individually in config. Experimental checks are disabled by default to reduce false positives. Alerts are informational; this release does not automatically punish players.

Discord webhook alerts are disabled by default. If enabled, configure a private HTTPS webhook URL in the local server config. Do not commit private webhook URLs.

## Build
Run `mvn -B clean package` with JDK 21. GitHub Actions builds the JAR and uploads it as an artifact; version tags beginning with `v` publish a GitHub Release.
