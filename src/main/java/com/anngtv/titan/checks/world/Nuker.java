package com.anngtv.titan.checks.world;
import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public final class Nuker extends AbstractCheck {
 private final Map<UUID,Long> ticks=new HashMap<>();private final Map<UUID,Integer> counts=new HashMap<>();
 public Nuker(TitanAntiCheat plugin){super(plugin,"Nuker","world");}
 @EventHandler public void onBreak(BlockBreakEvent event){
  if(!isEnabled())return;Player p=event.getPlayer();if(p.hasPermission("titan.bypass"))return;
  UUID id=p.getUniqueId();long tick=p.getWorld().getFullTime();
  if(ticks.getOrDefault(id,Long.MIN_VALUE)!=tick){ticks.put(id,tick);counts.put(id,0);}
  int count=counts.getOrDefault(id,0)+1;counts.put(id,count);
  if(count>plugin.getConfig().getInt("checks.world.nuker.max-breaks-per-tick",3))fail(p,0.5);
 }
}