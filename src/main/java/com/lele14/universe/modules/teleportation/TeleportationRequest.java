package com.lele14.universe.modules.teleportation;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;

public class TeleportationRequest {

    private final UUID sender;
    private final UUID target;

    private final TeleportationType teleportationType;

    private final long createdTime;
    private final long expiration;


    public TeleportationRequest(Player sender, Player target, TeleportationType type, int expiration) {

        this.sender = sender.getUniqueId();
        this.target = target.getUniqueId();
        this.teleportationType = type;

        this.createdTime = System.currentTimeMillis();
        this.expiration = expiration;

    }


    public Player getSender() {
        return Bukkit.getPlayer(sender);
    }

    public Player getTarget() {
        return Bukkit.getPlayer(target);
    }

    public TeleportationType getTeleportationType() {
        return teleportationType;
    }

    public long getCreatedTime() {
        return createdTime;
    }

    public long getExpiration() {
        return expiration;
    }


    public boolean isExpired() {

        long elapsedMillis = System.currentTimeMillis() - createdTime;
        long expirationMillis = expiration * 1000L;

        return elapsedMillis >= expirationMillis;
    }
}