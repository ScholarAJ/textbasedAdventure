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

                String trollExpected = "\n" + objList.get("Troll").getDesc() + "\n"; 
                String stoneExpected = "\n" + objList.get("Stone").getDesc() + "\n" + "You now have the Key_1" + "!" + "\n";
                String treeExpected = "\n" + objList.get("Tree").getDesc() + "\n";

                String trollResult = GameLogic.playerLook("Troll", state);
                String stoneResult = GameLogic.playerLook("Stone", state);
                String treeResult = GameLogic.playerLook("Tree", state);

                assertTrue(trollResult.equals(trollExpected));
                assertTrue(stoneResult.equals(stoneExpected));
                assertTrue(treeResult.equals(treeExpected));

            }
        );

        assertAll("Invalid look commands in Forest", 
            () -> {

                String invalidResult = GameLogic.playerLook("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            },
            () -> {

                // Reset state so player has no items
                initialize();

                // Examining key 1 before it is revealed
                String invalidResult = GameLogic.playerLook("Key_1", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            }
        );

        state.moveRoom(gameMap.get("Courtyard"));

        assertAll("Valid look commands in Courtyard", 
            () -> {

                String moatExpected = "\n" + objList.get("Moat").getDesc() + "\n";
                String bridgeExpected = "\n" + objList.get("Bridge").getDesc() + "\n";
                String castleExpected = "\n" + objList.get("Castle").getDesc() + "\n";
                String lakeExpected = "\n" + objList.get("Lake").getDesc() + "\n";

                String moatResult = GameLogic.playerLook("Moat", state);
                String bridgeResult = GameLogic.playerLook("Bridge", state);
                String castleResult = GameLogic.playerLook("Castle", state);;
                String lakeResult = GameLogic.playerLook("Lake", state);

                assertTrue(moatResult.equals(moatExpected));
                assertTrue(bridgeResult.equals(bridgeExpected));
                assertTrue(castleResult.equals(castleExpected));
                assertTrue(lakeResult.equals(lakeExpected));

            }
        );

        assertAll("Invalid look commands in Courtyard", 
            () -> {

                String invalidResult = GameLogic.playerLook("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            }
        );

        state.moveRoom(gameMap.get("Lake"));

        assertAll("Valid look commands in Lake", 
            () -> {

                String shovelExpected = "\n" + itemList.get("Shovel").getDesc() + "\n";
                String bcExpected = "\n" + objList.get("Chest").getDesc() + "\n";
                String fishExpected = "\n" + objList.get("Fish").getDesc() + "\n";
                String spExpected = "\n" + objList.get("Shoeprints").getDesc() + "\n";

                String shovelResult = GameLogic.playerLook("Shovel", state);
                String bcResult = GameLogic.playerLook("Chest", state);
                String fishResult = GameLogic.playerLook("Fish", state);
                String spResult = GameLogic.playerLook("Shoeprints", state);

                assertTrue(shovelResult.equals(shovelExpected));
                assertTrue(bcResult.equals(bcExpected));
                assertTrue(fishResult.equals(fishExpected));
                assertTrue(spResult.equals(spExpected));

            },
            () -> {

                // Set state for locked chest look command
                String userParam = "Chest";
                Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                GameLogic.playerTake("Shovel", state);
                GameLogic.playerUse("Shovel", userInput, state);

                String lcResult = GameLogic.playerLook("Chest", state);
                String lcExpected = "\n" + "You can now see a locked chest unearthed from the sand. There is " +
                "a heavy iron chain attached to the padlock, firmly constricting the lid. The chain appears rusted. " 
                + "You could probably break it off with enough force." + "\n";

                assertTrue(lcResult.equals(lcExpected));

                userInput.close();

            },
            () -> {

                // Set state for unlocked chest look command
                String userParam = "Chest";
                Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                GameLogic.playerUse("Shovel", userInput, state);

                String ucResult = GameLogic.playerLook("Chest", state);
                String ucExpected = "\n" + "Now that the padlock and chain are removed, you open the lid " +
                "of the chest. Inside, you find a large cyan trident and a small tear-shaped diamond." + "\n" 
                + "You now have the Trident" + "!" + "\n" + "You now have the Diamond_Tear" + "!" + "\n";

                assertTrue(ucResult.equals(ucExpected));

            }
        );

        assertAll("Invalid look commands in Lake", 
            () -> {

                String invalidResult = GameLogic.playerLook("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            },
            () -> {

                // Reset state so player has no items
                initialize();
                state.moveRoom(gameMap.get("Lake"));

                // Examining key 2 before it is revealed
                String invalidResult = GameLogic.playerLook("Key_2", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            },
            () -> {

                // Examining trident before it is revealed
                String invalidResult = GameLogic.playerLook("Trident", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            },
            () -> {

                // Examining diamond tear before it is revealed
                String invalidResult = GameLogic.playerLook("Diamond_Tear", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            }
        );

        state.moveRoom(gameMap.get("1st_Floor"));

        assertAll("Valid look commands in 1st_Floor", 
            () -> {

                String sdExpected = "\n" + objList.get("Star_Doors").getDesc() + "\n";
                String staircaseExpected = "\n" + objList.get("Staircase").getDesc() + "\n";
                String ssExpected = "\n" + objList.get("Spiral_Staircase").getDesc() + "\n";
                String doorExpected = "\n" + objList.get("Spruce_Door").getDesc() + "\n";

                String sdResult = GameLogic.playerLook("Star_Doors", state);
                String staircaseResult = GameLogic.playerLook("Staircase", state);
                String ssResult = GameLogic.playerLook("Spiral_Staircase", state);
                String doorResult = GameLogic.playerLook("Spruce_Door", state);

                assertTrue(sdResult.equals(sdExpected));
                assertTrue(staircaseResult.equals(staircaseExpected));
                assertTrue(ssResult.equals(ssExpected));
                assertTrue(doorResult.equals(doorExpected));

            }
        );

        assertAll("Invalid look commands in 1st_Floor", 
            () -> {

                String invalidResult = GameLogic.playerLook("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            } 
        );

        state.moveRoom(gameMap.get("Art_Gallery"));

        assertAll("Valid look commands in Art_Gallery", 
            () -> {
                
                String bsExpected = "\n" + objList.get("Bookshelf").getDesc() + "\n";
                String bookExpected = "\n" + objList.get("Gold_Book").getDesc() + "\n";
                String canvasExpected = "\n" + objList.get("Blank_Canvas").getDesc() + "\n";
                String vialExpected = "\n" + itemList.get("Green_Vial").getDesc() + "\n";

                String bsResult = GameLogic.playerLook("Bookshelf", state);
                String bookResult = GameLogic.playerLook("Gold_Book", state);
                String canvasResult = GameLogic.playerLook("Blank_Canvas", state);
                String vialResult = GameLogic.playerLook("Green_Vial", state);

                assertTrue(bsResult.equals(bsExpected));
                assertTrue(bookResult.equals(bookExpected));
                assertTrue(canvasResult.equals(canvasExpected));
                assertTrue(vialResult.equals(vialExpected));

            }
        );

        assertAll("Invalid look commands in Art_Gallery", 
            () -> {

                String invalidResult = GameLogic.playerLook("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't see anything like this in your surroundings." + "\n"));

            },
            () -> {

                String invalidResult = GameLogic.playerLook("Octagonal_Key", state);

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

        state.moveRoom(gameMap.get("Courtyard"));

        assertAll("Invalid take commands in Courtyard", 
            () -> {

                String invalidResult = GameLogic.playerTake("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't take this." + "\n"));

            }
        );

        state.moveRoom(gameMap.get("Lake"));

        assertAll("Valid take commands in Lake", 
            () -> {

                String shovelResult = GameLogic.playerTake("Shovel", state);

                assertTrue(shovelResult.equals("\n" + "You now have the Shovel!" + "\n"));

            }
        );

        assertAll("Invalid take commands in Lake", 
            () -> {

                String invalidResult = GameLogic.playerTake("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't take this." + "\n"));

            },
            () -> {

                // Attempt to take key without catching fish
                String invalidResult = GameLogic.playerTake("Key_2", state);

                assertTrue(invalidResult.equals("\n" + "You can't take this." + "\n"));

            },
            () -> {

                // Attempt to take trident without opening chest
                String invalidResult = GameLogic.playerTake("Trident", state);

                assertTrue(invalidResult.equals("\n" + "You can't take this." + "\n"));

            },
            () -> {

                // Attempt to take diamond tear without opening chest
                String invalidResult = GameLogic.playerTake("Diamond_Tear", state);

                assertTrue(invalidResult.equals("\n" + "You can't take this." + "\n"));

            }
        );

        state.moveRoom(gameMap.get("1st_Floor"));

        assertAll("Invalid take commands in 1st_Floor", 
            () -> {
                
                String invalidResult = GameLogic.playerTake("Dummy", state);

                assertTrue(invalidResult.equals("\n" + "You can't take this." + "\n"));

            }
        );

        state.moveRoom(gameMap.get("Art_Gallery"));

        assertAll("Valid take commands in Art_Gallery", 
            () -> {
        
                String vialResult = GameLogic.playerTake("Green_Vial", state);

                assertTrue(vialResult.equals("\n" + "You now have the Green_Vial!" + "\n"));

            }
        );

        assertAll("Invalid take commands in Art_Gallery", 
            () -> {

                String okResult = GameLogic.playerTake("Octagonal_Key", state);

                assertTrue(okResult.equals("\n" + "You can't take this." + "\n"));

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

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Forest"));

                String nResult = GameLogic.playerMove("N", state);
                String expected = "\n" + gameMap.get("Courtyard").getRoomDesc() + "\n";

                assertTrue(nResult.equals(expected));

            }
        );

        assertAll("Invalid move commands in Forest", 
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Forest"));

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

        state.moveRoom(gameMap.get("Courtyard"));

        assertAll("Valid move commands in Courtyard", 
            () -> {

                String northResult = GameLogic.playerMove("north", state);
                String expected = "\n" + gameMap.get("Lake").getRoomDesc() + "\n";

                assertTrue(northResult.equals(expected));

            }, 
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Courtyard"));

                String nResult = GameLogic.playerMove("N", state);
                String expected = "\n" + gameMap.get("Lake").getRoomDesc() + "\n";

                assertTrue(nResult.equals(expected));

            },
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Courtyard"));

                String northResult = GameLogic.playerMove("south", state);
                String expected = "\n" + gameMap.get("Forest").getRoomDesc() + "\n";

                assertTrue(northResult.equals(expected));

            }, 
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Courtyard"));

                String nResult = GameLogic.playerMove("S", state);
                String expected = "\n" + gameMap.get("Forest").getRoomDesc() + "\n";

                assertTrue(nResult.equals(expected));

            },
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Courtyard"));

                String northResult = GameLogic.playerMove("west", state);
                String expected = "\n" + "As soon as you attempt to cross the bridge, the fragile cobblestone crumbles from beneath your feet!" + "\n" + "\n" + "You have died!" + "\n";

                assertTrue(northResult.equals(expected));

            }, 
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Courtyard"));

                String nResult = GameLogic.playerMove("W", state);
                String expected = "\n" + "As soon as you attempt to cross the bridge, the fragile cobblestone crumbles from beneath your feet!" + "\n" + "\n" + "You have died!" + "\n";

                assertTrue(nResult.equals(expected));

            }
        );

        assertAll("Invalid move commands in Courtyard", 
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Courtyard"));

                String eastResult = GameLogic.playerMove("east", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(eastResult.equals(expected));

            },
            () -> {

                String eResult = GameLogic.playerMove("E", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(eResult.equals(expected));

            }
        );

        state.moveRoom(gameMap.get("Lake"));

        assertAll("Valid move commands in Lake", 
            () -> {

                String southResult = GameLogic.playerMove("south", state);
                String expected = "\n" + gameMap.get("Courtyard").getRoomDesc() + "\n";

                assertTrue(southResult.equals(expected));

            }, 
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Lake"));

                String sResult = GameLogic.playerMove("S", state);
                String expected = "\n" + gameMap.get("Courtyard").getRoomDesc() + "\n";

                assertTrue(sResult.equals(expected));

            }
        );

        assertAll("Invalid move commands in Lake",
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("Lake"));

                String eastResult = GameLogic.playerMove("north", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(eastResult.equals(expected));

            },
            () -> {

                String eResult = GameLogic.playerMove("N", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(eResult.equals(expected));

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

                String eastResult = GameLogic.playerMove("west", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(eastResult.equals(expected));

            },
            () -> {

                String eResult = GameLogic.playerMove("W", state);
                String expected = "\n" + "You can't move in this direction." + "\n";

                assertTrue(eResult.equals(expected));

            }
        );

        state.moveRoom(gameMap.get("1st_Floor"));

        assertAll("Valid move commands in 1st_Floor", 
            () -> {

                String southResult = GameLogic.playerMove("south", state);
                String expected = "\n" + gameMap.get("Cellar").getRoomDesc() + "\n";

                assertTrue(southResult.equals(expected));

            },
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("1st_Floor"));

                String sResult = GameLogic.playerMove("S", state);
                String expected = "\n" + gameMap.get("Cellar").getRoomDesc() + "\n";

                assertTrue(sResult.equals(expected));

            },
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("1st_Floor"));

                String eastResult = GameLogic.playerMove("east", state);
                String expected = "\n" + gameMap.get("Courtyard").getRoomDesc() + "\n";

                assertTrue(eastResult.equals(expected));

            },
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("1st_Floor"));

                String eResult = GameLogic.playerMove("E", state);
                String expected = "\n" + gameMap.get("Courtyard").getRoomDesc() + "\n";

                assertTrue(eResult.equals(expected));

            }
        );

        assertAll("Invalid move commands in 1st_Floor", 
            () -> {

                // Call moveRoom to reset state
                state.moveRoom(gameMap.get("1st_Floor"));

                String northResult = GameLogic.playerMove("north", state);
                String expected = "\n" + "The spruce door is locked." + "\n";

                assertTrue(northResult.equals(expected));

            },
            () -> {

                String nResult = GameLogic.playerMove("N", state);
                String expected = "\n" + "The spruce door is locked." + "\n";

                assertTrue(nResult.equals(expected));

            },
            () -> {

                String westResult = GameLogic.playerMove("west", state);
                String expected = "\n" + "The star doors are tightly shut. You attempt to pry them open, "
                + "but it looks like you need a key." + "\n";

                assertTrue(westResult.equals(expected));

            },
            () -> {

                String wResult = GameLogic.playerMove("W", state);
                String expected = "\n" + "The star doors are tightly shut. You attempt to pry them open, "
                + "but it looks like you need a key." + "\n";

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

                        assertAll("Using Key_1 on Diary", 
                            () -> {

                                // Create Scanner with simulated input
                                String userParam = "Diary";
                                Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                                // Set state so player has key 1
                                state.obtainItem("Key_1");

                                // Verify result message is correct for key use 
                                String keyResult = GameLogic.playerUse("Key_1", userInput, state);
                                String keyExpected = "\n" + "The key unlocks the diary with a click! It appears what you have found is actually a spellbook!" + "\n";

                                assertTrue(keyResult.equals(keyExpected));
                                
                                // Look at new spellbook item to confirm it exists
                                String sbResult = GameLogic.playerLook("Spellbook", state);
                                String sbExpected = "\n" + itemList.get("Spellbook").getDesc() + "\n";
                                
                                assertTrue(sbResult.equals(sbExpected));

                                userInput.close();

                            }
                        );

                    }, 
                    () -> {

                        String sbResult = GameLogic.playerUse("Spellbook", state);
                        String expected = "\n" + "You see no need to cast a spell here." + "\n";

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

                        userInput.close();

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

        assertAll("Use commands in Courtyard", 
            () -> {

                // Reacquire Spellbook for Courtyard test
                state.obtainItem("Diary");
                state.obtainItem("Key_1");
                String userParam = "Diary";
                Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));
                GameLogic.playerUse("Key_1", userInput, state);
                userInput.close();

                state.moveRoom(gameMap.get("Courtyard"));

                assertAll("Valid use commands", 
                    () -> {

                        String sbResult = GameLogic.playerUse("Spellbook", state);
                        String expected = "\n" + "You utter the words \"Light as a feather...\"" + " With a sudden woosh, you find yourself flying! " + 
                        "You float straight over the crumbling bridge and enter through the castle doors!" + "\n" + gameMap.get("1st_Floor").getRoomDesc() + "\n";
                        
                        assertTrue(sbResult.equals(expected));

                    }
                );
                
                assertAll("Invalid use commands", 
                    () -> {

                        String invalidResult = GameLogic.playerUse("Dummy", state);
                        String expected = "\n" + "You do not have this item!" + "\n";

                        assertTrue(invalidResult.equals(expected));

                    }
                );

            }
        );

        state.moveRoom(gameMap.get("Lake"));

        assertAll("Use commands in Lake", 
            () -> {

                // Obtain shovel before using
                state.obtainItem("Shovel");

                assertAll("Valid use commands", 
                    () -> {

                        // Create Scanner with simulated input
                        String userParam = "Chest";
                        Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                        // Test for using shovel first time
                        String shovelResult = GameLogic.playerUse("Shovel", userInput, state);
                        String expected = "\n" + "You dig deep, shoveling for a few minutes. " + 
                        "As you uncover the last patch of sand, you can clearly make out " + 
                        "a locked chest before you." + "\n";

                        assertTrue(shovelResult.equals(expected));

                        userInput.close();

                    },
                    () -> {

                        // Create Scanner with simulated input
                        String userParam = "Chest";
                        Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                        // Test for using shovel second time
                        String shovelResult = GameLogic.playerUse("Shovel", userInput, state);
                        String expected = "\n" + "You bash the spade of your shovel against the rusted chain. " 
                        + "With the applied force, " + "the chain breaks in two, sliding off the lid." + "\n";

                        assertTrue(shovelResult.equals(expected));

                        userInput.close();

                    },
                    () -> {

                        // Obtain trident before using
                        state.obtainItem("Trident");

                        // Create Scanner with simulated input
                        String userParam = "Fish";
                        Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                        String tridentResult = GameLogic.playerUse("Trident", userInput, state);
                        String expected = "\n" + "As you attempt to spear the fish with the trident, something miraculous " +
                        "happens! The moment the three-pronged weapon touched the surface of the lake, the waters parted " +
                        "beneath it! The fish you were aiming for, now rendered motionless, was pierced by the trident easily." + 
                        "You catch a glimpse of a golden key in the fish's mouth. Scooping it up, you pluck the key from " + 
                        "The fish's mouth." + "\n" + "You now have the Key_2!" + "\n";

                        assertTrue(tridentResult.equals(expected));

                        userInput.close();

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
                        state.moveRoom(gameMap.get("Lake"));

                        // Create Scanner with simulated input
                        String userParam = "Chest";
                        Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                        // Test for using shovel without item
                        String shovelResult = GameLogic.playerUse("Shovel", userInput, state);
                        String expected = "\n" + "You do not have this item!" + "\n";

                        assertTrue(shovelResult.equals(expected));

                        userInput.close();

                    }
                );

            }
        );

        state.moveRoom(gameMap.get("1st_Floor"));

        assertAll("Use commands in 1st_Floor", 
            () -> {

                assertAll("Valid use commands", 
                    () -> {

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
                        state.moveRoom(gameMap.get("1st_Floor"));

                        // Create Scanner with simulated input
                        String userParam = "";
                        Scanner userInput = new Scanner(new ByteArrayInputStream(userParam.getBytes()));

                        userInput.close();

                    }
                );

            }
        );
        
    }

}
