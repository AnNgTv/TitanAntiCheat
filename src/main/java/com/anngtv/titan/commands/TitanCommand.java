package com.anngtv.titan.commands;

import com.anngtv.titan.TitanAntiCheat;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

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
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            plugin.reloadConfig();
            sender.sendMessage(ChatColor.GREEN + "TitanAntiCheat configuration reloaded!");
            return true;
        }

        return true;
    }
}
