package com.github.scholaraj.textbasedAdventure.core.logic.data;

import java.util.HashMap;

// Class representing player object
public class Player {

    // Player's name
    private String playerName;
    // Last room player was in
    private Room lastRoom;
    // Player's inventory 
    private HashMap<String, Item> playerInv;

    // Constructor for player with specified inventory
    public Player(String name, HashMap<String, Item> inventory, Room startRoom) {

        playerName = name;
        playerInv = inventory;
        lastRoom = startRoom;

    }

    // Constructor for player with empty inventory
    public Player(String name, Room startRoom) {

        playerName = name;
        playerInv = new HashMap<String, Item>();

        // Add dagger to player's initial inventory
        playerInv.put("Dagger", new Item("Dagger", "A jeweled dagger you found on your person. Freshly sharpened."));
        
        lastRoom = startRoom;

    }

    // Getter for playerName
    public String getName() {
        return playerName;
    }

    // Getter for lastRoom
    public Room getLastRoom() {
        return lastRoom;
    }

    // Setter for lastRoom
    public void setLastRoom(Room newRoom) {
        lastRoom = newRoom;
    }

    /* Getter for playerInv 
    Returns copy of ArrayList */
    public HashMap<String, Item> getInv() {

        HashMap<String, Item> copyInv = new HashMap<String, Item>();

        copyInv.putAll(playerInv);

        return copyInv;

    }

    // Method to add item to playerInv
    public void addItem(Item item) {
        playerInv.put(item.getName(), item);
    }

    // Method to remove item from playerInv
    public Item removeItem(String itemName) {
        return playerInv.remove(itemName);
    }

}
