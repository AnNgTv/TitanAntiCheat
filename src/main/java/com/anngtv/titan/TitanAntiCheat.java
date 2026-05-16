package com.anngtv.titan;

import com.anngtv.titan.commands.TitanCommand;
import com.anngtv.titan.listeners.PlayerListener;
import com.anngtv.titan.manager.AlertManager;
import com.anngtv.titan.manager.CheckManager;
import com.anngtv.titan.manager.ViolationManager;
import com.anngtv.titan.packet.PacketHandler;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import org.bukkit.plugin.java.JavaPlugin;

public class TitanAntiCheat extends JavaPlugin {

    private static TitanAntiCheat instance;
    private ProtocolManager protocolManager;
    private ViolationManager violationManager;
    private AlertManager alertManager;
    private CheckManager checkManager;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        protocolManager = ProtocolLibrary.getProtocolManager();
        violationManager = new ViolationManager(this);
        alertManager = new AlertManager(this);
        checkManager = new CheckManager(this);

        protocolManager.addPacketListener(new PacketHandler(this));

        getCommand("titan").setExecutor(new TitanCommand(this));

        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);

        getLogger().info("TitanAntiCheat has been enabled with ProtocolLib support!");
    }

    @Override
    public void onDisable() {
        getLogger().info("TitanAntiCheat has been disabled!");
    }

    public static TitanAntiCheat getInstance() {
        return instance;
    }

    public ProtocolManager getProtocolManager() {
        return protocolManager;
    }

    public ViolationManager getViolationManager() {
        return violationManager;
    }

    public AlertManager getAlertManager() {
        return alertManager;
    }

    public CheckManager getCheckManager() {
        return checkManager;
    }
}
