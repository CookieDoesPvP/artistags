package com.fonts.artistags;

import org.bukkit.entity.Player;

import com.fonts.artistags.utils.Utils;

public class Tags {
	private Player p;

	public Tags(Player p) {
		this.p = p;
	}
	
	public void setTag(int i) {
		Main.getInstance().getConfig().set("player_data." + p.getUniqueId() + ".tag", i);
		Main.getInstance().saveConfig();
	}
	
	public int getTag() {
		return (Main.getInstance().getConfig().getInt("player_data." + p.getUniqueId() + ".tag"));
		
	}
	
	public String getTagPerm(int i) {
		return "artistags." + i;
	}
	
	public String getTagFromFile(int i) {
		return Utils.color(Main.getInstance().getConfig().getString("tags." + i + ".tag"));
		
		
	}
	
	
}
