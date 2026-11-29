package com.enderdevelopment.plugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.IronGolem;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.Location;

public final class Main extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    @EventHandler
    public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
        Player player = event.getPlayer();
        ItemStack itemInHand = player.getInventory().getItemInMainHand();

        if (event.getRightClicked().getType() == EntityType.IRON_GOLEM && itemInHand.getType().toString().contains("STONE")) {
            IronGolem golem = (IronGolem) event.getRightClicked();
            golem.setCustomName("Mossy Stone Golem");
            golem.setCustomNameVisible(true);
            golem.setPlayerCreated(true);
        }
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player && event.getEntity() instanceof IronGolem) {
            Player player = (Player) event.getDamager();
            IronGolem golem = (IronGolem) event.getEntity();

            if (golem.getCustomName() != null && golem.getCustomName().equals("Mossy Stone Golem")) {
                ItemStack itemInHand = player.getInventory().getItemInMainHand();
                if (itemInHand.getType().toString().contains("STONE")) {
                    // Find the nearest player to attack
                    Player target = findNearestPlayer(golem.getLocation());
                    if (target != null) {
                        golem.setTarget(target);
                    }
                }
            }
        }
    }

    private Player findNearestPlayer(Location location) {
        Player nearestPlayer = null;
        double nearestDistance = Double.MAX_VALUE;

        for (Player player : location.getWorld().getPlayers()) {
            double distance = player.getLocation().distance(location);
            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearestPlayer = player;
            }
        }

        return nearestPlayer;
    }
}