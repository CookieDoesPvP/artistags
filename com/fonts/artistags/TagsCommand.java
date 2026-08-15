package com.fonts.artistags;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import com.fonts.artistags.utils.ItemBuilder;
import com.fonts.artistags.utils.Utils;

public class TagsCommand implements CommandExecutor, Listener {

	@Override
	public boolean onCommand(CommandSender sender, Command arg1, String arg2, String[] arg3) {
		Player p = (Player) sender;
		
		createInventory1(p);
		
		
		return false;
	}
	
	@EventHandler
	public void invListener(InventoryClickEvent e) {
		
		  if (e.getClickedInventory() != null && e.getClickedInventory().getName().contains("Tags")) {
			     e.setCancelled(true);
		  }
		  
		  if (e.getCurrentItem() == null) {
			  return;
		  }
		  
		  Player p = (Player) e.getWhoClicked();
		  Tags t = new Tags(p);
		  
		  if (e.getCurrentItem().getType() == Material.NAME_TAG && p.hasPermission(t.getTagPerm(e.getSlot()+1))) {

		    	t.setTag(e.getSlot()+1);
		    	//p.sendMessage("Tag set to " + e.getSlot());
		    	p.sendMessage(Utils.color("&7Your tag has been set to " + t.getTagFromFile(e.getSlot())));
		    	
		  } else if (e.getCurrentItem().getType() == Material.NAME_TAG) {
			  p.sendMessage(Utils.color(Main.getInstance().getConfig().getString("unlock_tag_message")));
		  }
			     
	}
	
	public void createInventory1(Player p) {	
		Inventory inv = Bukkit.createInventory(p, 54, "Tags");
		
		 for(int i = 1 ; i < 45; i++){
			 try {
				 Tags t = new Tags(p);
				 if (p.hasPermission(t.getTagPerm(i))) {
					 ItemStack item = new ItemBuilder(Material.NAME_TAG, 1).setName(t.getTagFromFile(i)).addLoreLine("&aUNLOCKED").toItemStack();
					 inv.addItem(item);
				 } else {
					 ItemStack item = new ItemBuilder(Material.NAME_TAG, 1).setName(t.getTagFromFile(i)).addLoreLine("&cLOCKED").toItemStack();
					 inv.addItem(item);
				 }
				 
			 } catch (NullPointerException e) {
				// e.getStackTrace();
			 }
			 
		
			 
			 
		 }
		
		p.openInventory(inv);
		
		
	}

	

}
