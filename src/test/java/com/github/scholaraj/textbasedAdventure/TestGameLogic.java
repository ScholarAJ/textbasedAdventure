package com.github.scholaraj.textbasedAdventure;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;
import com.github.scholaraj.textbasedAdventure.core.logic.state.*;
import com.github.scholaraj.textbasedAdventure.core.logic.GameLogic;

public class TestGameLogic {

    HashMap<String, Item> itemList;
    HashMap<String, Obj> objList;
    HashMap<String, Room> gameMap;
    GameState state;

    @BeforeEach
    void initialize() {
        itemList = ReadData.readItems();
        objList = ReadData.readObjs();
        gameMap = ReadData.readLvData(itemList, objList);
        state = new GameState(gameMap, new Player("player", gameMap.get("Forest")));
    }

    @Test
    void testLook() {

    }

    @Test 
    void testTake() {

    }

    @Test
    void testMove() {

    }

    @Test
    void testUse() {

    }

}
