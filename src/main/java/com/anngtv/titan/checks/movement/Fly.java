package com.anngtv.titan.checks.movement;
import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.potion.PotionEffectType;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public final class Fly extends AbstractCheck {
 private final Map<UUID,Long> hoverSince=new HashMap<>();
 public Fly(TitanAntiCheat plugin){super(plugin,"Fly","movement");}
 @EventHandler public void onMove(PlayerMoveEvent event){
  if(!isEnabled())return; Player p=event.getPlayer(); UUID id=p.getUniqueId();
  if(p.hasPermission("titan.bypass")||p.getGameMode()==GameMode.CREATIVE||p.getGameMode()==GameMode.SPECTATOR||p.getAllowFlight()||p.isFlying()||p.isInsideVehicle()||p.isGliding()||p.hasPotionEffect(PotionEffectType.LEVITATION)||p.hasPotionEffect(PotionEffectType.SLOW_FALLING)||isInLiquid(p)||isNearClimbable(p)||isOnGround(p)){hoverSince.remove(id);return;}
  double dy=event.getTo().getY()-event.getFrom().getY(); long now=System.currentTimeMillis();
  if(Math.abs(dy)<0.015){long since=hoverSince.getOrDefault(id,now);hoverSince.putIfAbsent(id,now);if(now-since>1800){fail(p,1.0);hoverSince.put(id,now);}}
  else if(dy< -0.08)hoverSince.remove(id);
 }
}