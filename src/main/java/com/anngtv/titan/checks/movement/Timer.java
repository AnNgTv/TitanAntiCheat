package com.anngtv.titan.checks.movement;
import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public final class Timer extends AbstractCheck {
 private final Map<UUID,Long> lastSample=new HashMap<>();
 public Timer(TitanAntiCheat plugin){super(plugin,"Timer","movement");}
 @EventHandler public void onMove(PlayerMoveEvent event){
  if(!isEnabled())return; Player p=event.getPlayer();
  if(p.hasPermission("titan.bypass")||p.isInsideVehicle()||p.isFlying()||p.getAllowFlight()||event.getTo()==null)return;
  long now=System.nanoTime(), previous=lastSample.getOrDefault(p.getUniqueId(),now);lastSample.put(p.getUniqueId(),now);
  if(now-previous>0&&now-previous<8_000_000L)fail(p,0.25);
 }
}