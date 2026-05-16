package com.anngtv.titan.commands;

import com.anngtv.titan.TitanAntiCheat;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Map;

public class TitanCommand implements CommandExecutor {

    private final TitanAntiCheat plugin;

    public TitanCommand(TitanAntiCheat plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("titan.admin")) {
            sender.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(ChatColor.GOLD + "TitanAntiCheat v1.0.0");
            sender.sendMessage(ChatColor.YELLOW + "/titan reload - Reload configuration");
            sender.sendMessage(ChatColor.YELLOW + "/titan info <player> - Show player violations");
            sender.sendMessage(ChatColor.YELLOW + "/titan reset <player> - Reset player violations");
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            plugin.reloadConfig();
            sender.sendMessage(ChatColor.GREEN + "TitanAntiCheat configuration reloaded!");
            return true;
        }

        if (args[0].equalsIgnoreCase("info") && args.length > 1) {
            Player target = Bukkit.getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage(ChatColor.RED + "Player not found!");
                return true;
            }

            Map<String, Integer> vls = plugin.getViolationManager().getAllVLs(target);
            sender.sendMessage(ChatColor.GOLD + "--- " + target.getName() + "'s Violations ---");
            if (vls.isEmpty()) {
                sender.sendMessage(ChatColor.GRAY + "No violations found.");
            } else {
                vls.forEach((check, vl) -> sender.sendMessage(ChatColor.YELLOW + check + ": " + ChatColor.RED + vl));
            }
            return true;
        }

        if (args[0].equalsIgnoreCase("reset") && args.length > 1) {
            Player target = Bukkit.getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage(ChatColor.RED + "Player not found!");
                return true;
            }

            plugin.getViolationManager().removePlayerData(target.getUniqueId());
            sender.sendMessage(ChatColor.GREEN + "Reset violations for " + target.getName());
            return true;
        }

        return true;
    }
}
