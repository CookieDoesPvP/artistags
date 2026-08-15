package com.fonts.artistags;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

	public void onEnable() {
		Bukkit.getPluginManager().registerEvents(new ChatListener(), this);
		Bukkit.getPluginManager().registerEvents(new TagsCommand(), this);
		getCommand("tags").setExecutor(new TagsCommand());
		
		saveDefaultConfig();
		
	}
	
	public void onDisable() {
		saveConfig();
		
		
	}
	
	
	public static Main getInstance() {
	  return getPlugin(Main.class);
	}	
	
}
