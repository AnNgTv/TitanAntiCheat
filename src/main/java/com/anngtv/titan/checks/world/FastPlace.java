package com.anngtv.titan.checks.world;
import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockPlaceEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public final class FastPlace extends AbstractCheck {
 private final Map<UUID,Long> lastPlace=new HashMap<>();
 public FastPlace(TitanAntiCheat plugin){super(plugin,"FastPlace","world");}
 @EventHandler public void onPlace(BlockPlaceEvent event){
  if(!isEnabled())return;Player p=event.getPlayer();if(p.hasPermission("titan.bypass")||p.getGameMode()==GameMode.CREATIVE)return;
  long now=System.currentTimeMillis(),prev=lastPlace.getOrDefault(p.getUniqueId(),now);lastPlace.put(p.getUniqueId(),now);
  if(now-prev<plugin.getConfig().getLong("checks.world.fastplace.min-interval-ms",90L))fail(p,0.5);
 }
}