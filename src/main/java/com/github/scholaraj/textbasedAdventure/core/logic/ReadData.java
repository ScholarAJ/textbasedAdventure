package com.github.scholaraj.textbasedAdventure.core.logic;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// Class for reading files
public class ReadData {

    public static Room readLvData() {

    }

    public static Item readItem(String itemName) {

        try (BufferedReader itemReader = new BufferedReader(new FileReader("items.txt"))) {

            Item item;

            String itemDesc = "";
            String currLine = itemReader.readLine();

            while (currLine != null) {

                if (itemName.equals(currLine)) {

                    currLine = itemReader.readLine();

                    while (!currLine.equals("End")) {

                        itemDesc += currLine + " ";

                        currLine = itemReader.readLine();

                    }

                }

                currLine = itemReader.readLine();

            }

            item = (!itemDesc.isEmpty()) ? new Item(itemName, itemDesc) : null;

            return item;

        }

        catch (IOException error) {

            return null;

        }

    }

    public static Obj readObj(String objName) {

        try (BufferedReader objReader = new BufferedReader(new FileReader("obj.txt"))) {

            Obj obj;

            String objDesc = "";
            String objType = "";
            String currLine = objReader.readLine();

            while (currLine != null) {

                if (objName.equals(currLine)) {

                    currLine = objReader.readLine();

                    while (currLine.equals("End")) {

                        if (currLine.contains("Type: ")) {
                            currLine.replace("Type: ", "");
                            objType = currLine;
                        }

                        else {
                            objDesc += currLine + " ";
                        }

                        objReader.readLine();

                    }

                }

                currLine = objReader.readLine();

            }

            obj = (!objDesc.isEmpty() && !objType.isEmpty()) ? new Obj(objName, objDesc, objType) : null;

            return obj;

        }

        catch (IOException error) {

            return null;

        }

    }

}
