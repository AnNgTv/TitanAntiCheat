package com.anngtv.titan;

import com.anngtv.titan.commands.TitanCommand;
import com.anngtv.titan.listeners.PlayerListener;
import com.anngtv.titan.manager.AlertManager;
import com.anngtv.titan.manager.CheckManager;
import com.anngtv.titan.manager.ViolationManager;
import com.anngtv.titan.packet.PacketHandler;
import com.anngtv.titan.utils.DiscordWebhook;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class TitanAntiCheat extends JavaPlugin {
    private ProtocolManager protocolManager;
    private ViolationManager violationManager;
    private AlertManager alertManager;
    private CheckManager checkManager;
    private PacketHandler packetHandler;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        if (getServer().getPluginManager().getPlugin("ProtocolLib") == null) {
            getLogger().severe("ProtocolLib is required. Disabling TitanAntiCheat.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        protocolManager = ProtocolLibrary.getProtocolManager();
        violationManager = new ViolationManager(this);
        DiscordWebhook webhook = new DiscordWebhook(this);
        alertManager = new AlertManager(this, webhook);
        checkManager = new CheckManager(this);
        packetHandler = new PacketHandler(this);
        protocolManager.addPacketListener(packetHandler);

        PluginCommand command = getCommand("titan");
        if (command != null) command.setExecutor(new TitanCommand(this));
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        getLogger().info("TitanAntiCheat 1.1.0 enabled.");
    }

    @Override
    public void onDisable() {
        if (protocolManager != null) protocolManager.removePacketListeners(this);
        getServer().getScheduler().cancelTasks(this);
        if (violationManager != null) violationManager.clear();
        getLogger().info("TitanAntiCheat disabled.");
    }

    public ProtocolManager getProtocolManager() { return protocolManager; }
    public ViolationManager getViolationManager() { return violationManager; }
    public AlertManager getAlertManager() { return alertManager; }
    public CheckManager getCheckManager() { return checkManager; }
    public PacketHandler getPacketHandler() { return packetHandler; }
}