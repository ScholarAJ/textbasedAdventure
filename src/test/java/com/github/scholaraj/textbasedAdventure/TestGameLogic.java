package com.github.scholaraj.textbasedAdventure;

import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Scanner;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.github.scholaraj.textbasedAdventure.core.logic.data.*;
import com.github.scholaraj.textbasedAdventure.core.logic.state.*;
import com.github.scholaraj.textbasedAdventure.core.logic.GameLogic;

public class TestGameLogic {

    HashMap<String, Item> itemList;
    HashMap<String, Obj> objList;
    HashMap<String, Room> gameMap;
    GameState state;

    // Method to set initial game state
    @BeforeEach
    void initialize() {
        itemList = ReadData.readItems();
        objList = ReadData.readObjs();
        gameMap = ReadData.readLvData(itemList, objList);
        state = new GameState(gameMap, new Player("player", gameMap.get("Forest")));
    }

    @Test
    void testLook() {

        assertAll("Valid look commands in Forest", 
            () -> {

                String trollResult = GameLogic.playerLook("Troll", state);
                String stoneResult = GameLogic.playerLook("Stone", state);
                String treeResult = GameLogic.playerLook("Tree", state);

                String trollExpected = "\n" + objList.get("Troll").getDesc() + "\n"; 
                String stoneExpected = "\n" + objList.get("Stone").getDesc() + "\n" + "You now have the Key_1" + "!" + "\n";
                String treeExpected = "\n" + objList.get("Tree").getDesc() + "\n";

                assertTrue(trollResult.equals(trollExpected));

                assertTrue(stoneResult.equals(stoneExpected));

                assertTrue(treeResult.equals(treeExpected));

            }
        );

        assertAll("Invalid look commands in Forest", 
            () -> {

                String invalidResult = GameLogic.playerLook("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            }
        );

    }

    @Test 
    void testTake() {

        assertAll("Valid take commands in Forest", 
            () -> {

                String diaryResult = GameLogic.playerTake("Diary", state);

                assertTrue(diaryResult.equals("\n" + "You now have the Diary!" + "\n"));

            }
        );

        assertAll("Invalid take commands in Forest", 
            () -> {

                String invalidResult = GameLogic.playerTake("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't take this." + "\n"));

            }
        );

    }

    @Test
    void testMove() {

        assertAll("Valid move commands in Forest", 
            () -> {

                String northResult = GameLogic.playerMove("north", state);
                String expected = "\n" + gameMap.get("Courtyard").getRoomDesc() + "\n";

                assertTrue(northResult.equals(expected));

            }, 
            () -> {

                // Call initialize to reset state
                initialize();

                String nResult = GameLogic.playerMove("N", state);
                String expected = "\n" + gameMap.get("Courtyard").getRoomDesc() + "\n";

                assertTrue(nResult.equals(expected));

            }
        );

        assertAll("Invalid move commands in Forest", 
            () -> {

                // Call initialize to reset state
                initialize();

                String invalidResult = GameLogic.playerMove("unknown", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(invalidResult.equals(expected));

            }, 
            () -> {

                String southResult = GameLogic.playerMove("south", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(southResult.equals(expected));

            },
            () -> {

                String sResult = GameLogic.playerMove("S", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(sResult.equals(expected));

            },
            () -> {

                String eastResult = GameLogic.playerMove("east", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(eastResult.equals(expected));

            },
            () -> {

                String eResult = GameLogic.playerMove("E", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(eResult.equals(expected));

            },
            () -> {

                String westResult = GameLogic.playerMove("west", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(westResult.equals(expected));

            },
            () -> {

                String wResult = GameLogic.playerMove("W", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(wResult.equals(expected));

            }
        );

    }

    @Test
    void testUse() {

        assertAll("Use commands in Forest", 
            () -> {

                // Acquire diary before using
                state.obtainItem("Diary");

                assertAll("Valid use commands", 
                    () -> {

                        String diaryResult = GameLogic.playerUse("Diary", state);
                        String expected = "\n" + "The diary is locked!" + "\n";

                        assertTrue(diaryResult.equals(expected));

                    },
                    () -> {

                        // Create Scanner with simulated input
                        String userParam = "Diary";
                        Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                        // Set state so player has key 1
                        state.obtainItem("Key_1");
                        GameLogic.playerUse("Key_1", userInput, state);
                        
                        // Look at new spellbook item
                        String sbResult = GameLogic.playerLook("Spellbook", state);
                        String expected = "\n" + itemList.get("Spellbook").getDesc() + "\n";
                        
                        assertTrue(sbResult.equals(expected));

                    }, 
                    () -> {

                        // Create Scanner with simulated input
                        String userParam = "Troll";
                        Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                        String daggerResult = GameLogic.playerUse("Dagger", userInput, state);
                        String expected = "\n" + "As you prepare to attack the troll, its eyes snap open suddenly! It grabs your arm and crushes your wrist painfully!"
                        + " You barely have the chance to process what has happened before it smashes your head with its club!!" + "\n" + "\n" + "You have died!" + "\n";

                        assertTrue(daggerResult.equals(expected));

                    }
                );

                assertAll("Invalid use commands", 
                    () -> {

                        String invalidResult = GameLogic.playerUse("Dummy", state);
                        String expected = "\n" + "You do not have this item!" + "\n";

                        assertTrue(invalidResult.equals(expected));

                    }, 
                    () -> {

                        // Reset state so player has no items
                        initialize();

                        // Using Diary before player obtains it
                        String diaryResult = GameLogic.playerUse("Diary", state);
                        String expected = "\n" + "You do not have this item!" + "\n";

                        assertTrue(diaryResult.equals(expected));

                    },
                    () -> {
                        
                        // Using Spellbook before player obtains it
                        String sbResult = GameLogic.playerUse("Spellbook", state);
                        String expected = "\n" + "You do not have this item!" + "\n";
                        
                        assertTrue(sbResult.equals(expected));

                    }
                );

            }
        );
        

    }

}
