package com.anngtv.titan.checks.combat;
import com.anngtv.titan.TitanAntiCheat;
import com.anngtv.titan.checks.AbstractCheck;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public final class AutoClicker extends AbstractCheck {
 private final Map<UUID,Deque<Long>> clicks=new HashMap<>();
 public AutoClicker(TitanAntiCheat plugin){super(plugin,"AutoClicker","combat");}
 @EventHandler public void onInteract(PlayerInteractEvent event){
  if(!isEnabled()||(event.getAction()!=Action.LEFT_CLICK_AIR&&event.getAction()!=Action.LEFT_CLICK_BLOCK))return;
  Player p=event.getPlayer();if(p.hasPermission("titan.bypass"))return;
  long now=System.currentTimeMillis();Deque<Long> q=clicks.computeIfAbsent(p.getUniqueId(),k->new ArrayDeque<>());q.addLast(now);
  while(!q.isEmpty()&&now-q.peekFirst()>1000)q.removeFirst();
  if(q.size()>plugin.getConfig().getInt("checks.combat.autoclicker.max-cps",20))fail(p,0.25);
 }
}