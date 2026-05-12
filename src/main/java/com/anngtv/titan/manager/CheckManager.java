package com.anngtv.titan.manager;

import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import com.anngtv.titan.checks.combat.AutoClicker;
import com.anngtv.titan.checks.combat.KillAura;
import com.anngtv.titan.checks.combat.Reach;
import com.anngtv.titan.checks.combat.Velocity;
import com.anngtv.titan.checks.movement.Fly;
import com.anngtv.titan.checks.movement.Jesus;
import com.anngtv.titan.checks.movement.NoFall;
import com.anngtv.titan.checks.movement.Speed;
import com.anngtv.titan.checks.movement.Spider;
import com.anngtv.titan.checks.movement.Step;
import com.anngtv.titan.checks.movement.Timer;
import com.anngtv.titan.checks.world.FastPlace;
import com.anngtv.titan.checks.world.Nuker;
import org.bukkit.Bukkit;

import java.util.ArrayList;
import java.util.List;

public class CheckManager {

    private final TitanAntiCheat plugin;
    private final List<AbstractCheck> checks = new ArrayList<>();

    public CheckManager(TitanAntiCheat plugin) {
        this.plugin = plugin;
        registerChecks();
    }

    private void registerChecks() {
        // Movement
        addCheck(new Fly(plugin));
        addCheck(new Speed(plugin));
        addCheck(new Timer(plugin));
        addCheck(new Jesus(plugin));
        addCheck(new Step(plugin));
        addCheck(new NoFall(plugin));
        addCheck(new Spider(plugin));
        
        // Combat
        addCheck(new KillAura(plugin));
        addCheck(new Reach(plugin));
        addCheck(new Velocity(plugin));
        addCheck(new AutoClicker(plugin));

        // World
        addCheck(new FastPlace(plugin));
        addCheck(new Nuker(plugin));
        
        // Register all listeners
        checks.forEach(check -> Bukkit.getPluginManager().registerEvents(check, plugin));
    }

    private void addCheck(AbstractCheck check) {
        checks.add(check);
    }

    public List<AbstractCheck> getChecks() {
        return checks;
    }
}
