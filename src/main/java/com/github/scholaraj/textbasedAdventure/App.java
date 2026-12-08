package com.github.scholaraj.textbasedAdventure;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Scanner;

import com.github.scholaraj.textbasedAdventure.core.cmd.*;
import com.github.scholaraj.textbasedAdventure.core.logic.data.*;
import com.github.scholaraj.textbasedAdventure.core.logic.state.*;

public class App {
    
    public static void main(String[] args) {

        ArrayList<Item> itemList = ReadData.readItems();
        ArrayList<Obj> objList = ReadData.readObjs();
        HashMap<String, Room> gameMap = ReadData.readLvData(itemList, objList);

        Scanner scnr = new Scanner(System.in);

        System.out.println("Hello player. What is your name?");

        String userInput = scnr.nextLine();
        Player currPlayer = new Player(userInput, gameMap.get("Forest"));

        System.out.println("Welcome, " + currPlayer.getName() + "!");

        scnr.close();

    }

}
