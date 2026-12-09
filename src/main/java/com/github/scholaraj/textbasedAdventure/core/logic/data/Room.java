package com.github.scholaraj.textbasedAdventure.core.logic.data;

import java.util.HashMap;

// Class representing room object
public class Room {

    // Name of room
    private String roomName;
    // Description of room
    private String roomDesc;

    // Environment of room (stores entities)
    private HashMap<String, Obj> roomEnv;
    // Inventory of room (stores items)
    private HashMap<String, Item> roomInv;

    // Variables for adjacent rooms 
    private String northAdj;
    private String southAdj;
    private String eastAdj;
    private String westAdj;

    public Room(String name, String desc, HashMap<String, Obj> environment, HashMap<String, Item> inventory) {

        roomName = name;
        roomDesc = desc;

        roomEnv = environment;
        roomInv = inventory;

    }

    public Room(String name, String desc, HashMap<String, Obj> environment) {

        roomName = name;
        roomDesc = desc;

        roomEnv = environment;
        roomInv = new HashMap<String, Item>();

    }

    public Room(String name, String desc) {

        roomName = name;
        roomDesc = desc;

        roomEnv = new HashMap<String, Obj>();
        roomInv = new HashMap<String, Item>();

    }

    // Getter for roomNate
    public String getRoomName() {
        return roomName;
    }

    // Getter for roomDesc
    public String getRoomDesc() {
        return roomDesc;
    } 

    /* Getter for roomInv 
    Returns copy of ArrayList */
    public HashMap<String, Item> getRoomInv() {

        HashMap<String, Item> copyInv = new HashMap<String, Item>();

        copyInv.putAll(roomInv);

        return copyInv;

    }

    // Method to add item to roomInv
    public void addRoomItem(Item item) {
        roomInv.put(item.getName(), item);
    }

    // Method to remove item from roomInv
    public Item removeRoomItem(String itemName) {
        return roomInv.remove(itemName);
    }

    /* Getter for roomEnv 
    Returns copy of ArrayList */
    public HashMap<String, Obj> getRoomEnv() {

        HashMap<String, Obj> copyEnv = new HashMap<String, Obj>();

        copyEnv.putAll(roomEnv);

        return copyEnv;

    }

    // Method to add obj to roomEnv
    public void addRoomObj(Obj obj) {
        roomEnv.put(obj.getName(), obj);
    }

    // Method to remove obj from roomEnv
    public Obj removeRoomObj(String objName) {
        return roomEnv.remove(objName);
    }

    // Getter for northAdj
    public String getNorth() {
        return northAdj;
    }

    // Setter for northAdj
    public void setNorth(String northRoom) {
        northAdj = northRoom;
    }

    // Getter for southAdj
    public String getSouth() {
        return southAdj;
    }

    // Setter for southAdj
    public void setSouth(String southRoom) {
        southAdj = southRoom;
    }

    // Getter for eastAdj
    public String getEast() {
        return eastAdj;
    }

    // Setter for eastAdj
    public void setEast(String eastRoom) {
        eastAdj = eastRoom;
    }

    // Getter for westAdj
    public String getWest() {
        return westAdj;
    }

    // Setter for westAdj
    public void setWest(String westRoom) {
        westAdj = westRoom;
    }

    @Override 
    public String toString() {
        return roomName + "\n" + roomDesc;
    }

}
