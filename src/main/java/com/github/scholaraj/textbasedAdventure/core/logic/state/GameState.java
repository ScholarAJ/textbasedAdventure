package com.github.scholaraj.textbasedAdventure.core.logic.state;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

import java.util.HashMap;
import java.util.ArrayList;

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

    public void updateObj(String entityName, String updatedDesc) {

        ArrayList<Obj> roomEnv = currPlayer.getLastRoom().getRoomEnv();

        for (int i = 0; i < roomEnv.size(); i++) {

            if (entityName == roomEnv.get(i).getName()) roomEnv.get(i).setDesc(updatedDesc);

        }

    }

    public HashMap<String, Room> getMap() {
        return gameMap;
    }

    public Player getCurrPlayer() {
        return currPlayer;
    }

}
