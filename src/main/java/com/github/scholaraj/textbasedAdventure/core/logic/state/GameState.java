package com.github.scholaraj.textbasedAdventure.core.logic.state;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

import java.util.HashMap;

public class GameState {
    
    private Player currPlayer;
    private HashMap<String, Room> gameMap;
    
    public GameState(HashMap<String, Room> gameMap) {

        this.gameMap = gameMap;
        this.currPlayer = new Player("player", gameMap.get("Forest"));

    }

    public GameState(HashMap<String, Room> gameMap, Player player) {

        this.gameMap = gameMap;
        this.currPlayer = player;

    }

    public void moveRoom(Room room) {
        currPlayer.setLastRoom(room);
    }

    public void obtainItem(String item) {

        Room currRoom = currPlayer.getLastRoom();
        Item obtainedItem = currRoom.removeRoomItem(item); 
        currPlayer.addItem(obtainedItem);

    }

    public void discardItem(String item) {
        currPlayer.removeItem(item);
    }

    public void updateObj(String entityName, String updatedDesc) {

        HashMap<String, Obj> roomEnv = currPlayer.getLastRoom().getRoomEnv();
        Obj obj = roomEnv.get(entityName);
        obj.setDesc(updatedDesc);

    }

    public HashMap<String, Room> getMap() {
        return gameMap;
    }

    public Player getCurrPlayer() {
        return currPlayer;
    }

}
