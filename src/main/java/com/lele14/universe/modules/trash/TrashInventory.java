package com.lele14.universe.modules.trash;

import com.lele14.universe.utils.UtilsManager;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TrashInventory implements Listener {

    private Component inventoryName;
    private int inventorySize;

    private final Map<UUID, Inventory> openTrashes = new HashMap<>();

    public void openInventory(Player p) {

        Inventory inventory = Bukkit.createInventory(null, inventorySize, inventoryName);

        ItemStack confirm = new ItemStack(Material.EMERALD_BLOCK);
        ItemMeta confirmMeta = confirm.getItemMeta();
        confirmMeta.displayName(UtilsManager.format("<#78f09a><b><italic:false>Confirmer</b></#78f09a>"));
        confirmMeta.lore(null);
        confirm.setItemMeta(confirmMeta);

        ItemStack cancel = new ItemStack(Material.REDSTONE_BLOCK);
        ItemMeta cancelMeta = cancel.getItemMeta();
        cancelMeta.displayName(UtilsManager.format("<#f22222><b><italic:false>Annulé</b></#f22222>"));
        cancelMeta.lore(null);
        cancel.setItemMeta(cancelMeta);

        inventory.setItem((inventorySize - 9) + 3, cancel);
        inventory.setItem((inventorySize - 9) + 5, confirm);

        p.openInventory(inventory);
        openTrashes.put(p.getUniqueId(), inventory);
        p.sendMessage(UtilsManager.format("<#78f09a>✔ Vous avez ouvert la poubelle !</#78f09a>"));
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {

        if (!(e.getWhoClicked() instanceof Player p)) return;
        Inventory inventory = openTrashes.get(p.getUniqueId());

        if (inventory == null || !e.getView().getTopInventory().equals(inventory)) return;
        if (e.getClickedInventory() == null || !e.getClickedInventory().equals(inventory)) return;

        int size = inventory.getSize();

        int slot = e.getRawSlot();
        int confirmSlot = (size - 9) + 5;
        int cancelSlot = (size - 9) + 3;

        // Détection des clicks

        if (slot == confirmSlot) {

            e.setCancelled(true);
            p.closeInventory();
            openTrashes.remove(p.getUniqueId());
        }

        if (slot == cancelSlot) {

            e.setCancelled(true);

            for (int currentSlot = 0; currentSlot < inventory.getSize(); currentSlot++) {

                if (currentSlot == confirmSlot) continue;
                if (currentSlot == cancelSlot) continue;

                ItemStack currentItem = inventory.getItem(currentSlot);

                if (currentItem != null) {

                    p.getInventory().addItem(currentItem);
                    inventory.setItem(currentSlot, null);
                }
            }

            p.closeInventory();
            openTrashes.remove(p.getUniqueId());
        }

    }

    @EventHandler
    public void onClose(InventoryCloseEvent e) {

        openTrashes.remove(e.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {

        openTrashes.remove(e.getPlayer().getUniqueId());
    }


    public void setName(Component name) {

        inventoryName = name;
    }

    public void setSize(int size) {

        inventorySize = size;
    }
}