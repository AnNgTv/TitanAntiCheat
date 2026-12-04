package com.anngtv.titan.checks.combat;
import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerVelocityEvent;
public final class Velocity extends AbstractCheck {
 public Velocity(TitanAntiCheat plugin){super(plugin,"Velocity","combat");}
 @EventHandler public void onVelocity(PlayerVelocityEvent event){
  if(!isEnabled()||event.getPlayer().hasPermission("titan.bypass"))return;
  // Velocity events alone do not prove anti-knockback; correlate with subsequent movement before flagging.
 }
}