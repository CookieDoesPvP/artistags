package com.fonts.artistags;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatListener implements Listener {

	@EventHandler
	public void onChat(AsyncPlayerChatEvent e){
        Player p = e.getPlayer();
        Tags t = new Tags(p);
        //p.sendMessage(tag);
       try {
            String tag = t.getTagFromFile(t.getTag());
            String f = e.getFormat().replaceAll("\\{TAG\\}", tag);
            e.setFormat(f);
        } catch(NullPointerException gdsg) {
            String f = e.getFormat().replaceAll("\\{TAG\\}", "");
            e.setFormat(f);
        }
}
	
}
