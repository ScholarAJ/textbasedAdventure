package com.github.scholaraj.textbasedAdventure.core.logic.data;

// Four-way linked list class representing map layout
public class GameMap {
    
    // Reference variable for first room in map
    private Room head;

    public GameMap(Room head) {
        this.head = head;
    }

    // Getter for head
    public Room getHead() {
        return this.head;
    }

    // Setter for head
    public void setHead(Room head) {
        this.head = head;
    }

}
