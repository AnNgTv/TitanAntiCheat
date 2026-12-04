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
public final class Speed extends AbstractCheck {
 private final Map<UUID,Long> starts=new HashMap<>();
 private final Map<UUID,Double> distances=new HashMap<>();
 public Speed(TitanAntiCheat plugin){super(plugin,"Speed","movement");}
 @EventHandler public void onMove(PlayerMoveEvent event){
  if(!isEnabled())return; Player p=event.getPlayer();
  if(p.hasPermission("titan.bypass")||p.getGameMode()==GameMode.CREATIVE||p.getGameMode()==GameMode.SPECTATOR||p.getAllowFlight()||p.isInsideVehicle()||p.isGliding()||p.isFlying())return;
  if(event.getTo()==null||event.getFrom().getWorld()!=event.getTo().getWorld())return;
  double dx=event.getTo().getX()-event.getFrom().getX(), dz=event.getTo().getZ()-event.getFrom().getZ();
  if(Math.abs(dx)+Math.abs(dz)>8)return;
  UUID id=p.getUniqueId(); long now=System.nanoTime(), start=starts.getOrDefault(id,now);
  distances.put(id,distances.getOrDefault(id,0.0)+Math.hypot(dx,dz));
  if(now-start>=1_000_000_000L){
   double allowed=plugin.getConfig().getDouble("checks.movement.speed.max-distance-per-second",11.0);
   if(p.hasPotionEffect(PotionEffectType.SPEED))allowed*=1.0+0.2*(p.getPotionEffect(PotionEffectType.SPEED).getAmplifier()+1);
   if(distances.getOrDefault(id,0.0)>allowed)fail(p,1.0);
   distances.put(id,0.0);starts.put(id,now);
  }else starts.putIfAbsent(id,start);
 }
}