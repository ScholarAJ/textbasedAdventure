package com.github.scholaraj.textbasedAdventure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.github.scholaraj.textbasedAdventure.core.logic.ReadData;
import com.github.scholaraj.textbasedAdventure.core.logic.data.*;

public class TestReadData {

    /* Test class for ReadData */
    
    // Method to test reading item data
    @Test 
    void testReadItem() {

        assertAll("Valid item input", 

            () -> {

                Item testItem = ReadData.readItem("Dagger");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Dagger"));

                assertTrue(testItem.getDesc().equals("A jeweled dagger you found on your person. Freshly sharpened."));

            },

            () -> {

                Item testItem = ReadData.readItem("Lckd_Diary");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Lckd_Diary"));

                assertTrue(testItem.getDesc().equals("A leather-bound diary with a keyed padlock attached to its strap."));

            },

            () -> {

                Item testItem = ReadData.readItem("Spellbook");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Spellbook"));

                assertTrue(testItem.getDesc().equals("A mysterious book you found in the forest, revealed to contain a wizard's spells and incantations."));

            },

            () -> {

                Item testItem = ReadData.readItem("Key_1");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Key_1"));

                assertTrue(testItem.getDesc().equals("A key you found underneath a fake stone in the forest."));

            },

            () -> {

                Item testItem = ReadData.readItem("Key_2");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Key_2"));

                assertTrue(testItem.getDesc().equals("A second key you found inside the rainbow fish's mouth."));

            },

            () -> {

                Item testItem = ReadData.readItem("Trident");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Trident"));

                assertTrue(testItem.getDesc().equals("A cyan trident with an elaborate design. It flows like the waves of the ocean."));

            },

            () -> {

                Item testItem = ReadData.readItem("Diamond_Tear");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Diamond_Tear"));

                assertTrue(testItem.getDesc().equals("A strange jewel fashioned in the shape of a tear."));

            },

            () -> {

                Item testItem = ReadData.readItem("Octa_Key");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Octa_Key"));

                assertTrue(testItem.getDesc().equals("An octagonal key you found inside a blank canvas."));

            },

            () -> {

                Item testItem = ReadData.readItem("Grn_Vial");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Grn_Vial"));

                assertTrue(testItem.getDesc().equals("A green potion that sizzles when you shake it."));

            },

            () -> {

                Item testItem = ReadData.readItem("Torch");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Torch"));

                assertTrue(testItem.getDesc().equals("A torch that's currently burning. You might need this to see in dark places."));

            },

            () -> {

                Item testItem = ReadData.readItem("Flame_Ruby");

                assertNotNull(testItem);

                assertTrue(testItem.getName().equals("Flame_Ruby"));

                assertTrue(testItem.getDesc().equals("A flame-shaped ruby that's warm to the touch."));

            }

        );

        assertAll("Invalid item input", 

            () -> {

                Item testItem = ReadData.readItem("Dummy");

                assertNull(testItem);

            }

        );

    }

    // Method to test reading entity data
    @Test 
    void testReadObj() {

        assertAll("Valid entity input", 
        
            () -> {

                Obj testObj = ReadData.readObj("Tree");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Tree"));

                assertTrue(testObj.getDesc().equals("A wide, towering oak atop a small hill. You can see its roots penetrating the earth beneath you. There's also a small, oddly shaped stone near its base."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            },

            () -> {

                Obj testObj = ReadData.readObj("Troll");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Troll"));

                assertTrue(testObj.getDesc().equals("A large, sleeping hulk with pointed ears and a large club at its side. You get the feeling you don't wish to wake this savage creature."));

                assertTrue(testObj.getType().equals("Enemy"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Stone");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Stone"));

                assertTrue(testObj.getDesc().equals("As you inspect the oddly-shaped stone closer, you notice that its bottom is entirely flat. Flipping it over, you find a small golden key inside."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            },
            
            () -> {

                Obj testObj = ReadData.readObj("Chest");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Chest"));

                assertTrue(testObj.getDesc().equals("There is a corner of a wooden box visible. You would have to dig it out from the sand to inspect it closer."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Fish");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Fish"));

                assertTrue(testObj.getDesc().equals("You are amazed by the sheer agility of this rainbow-scaled fish darting back and forth beneath the waters. You might be able to catch it with the right tool."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            },
            
            () -> {

                Obj testObj = ReadData.readObj("Prints");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Prints"));

                assertTrue(testObj.getDesc().equals("A small set of shoeprints left by a pair of medieval boots. Whoever left these might be inside the castle you found earlier."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Star_Doors");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Star_Doors"));

                assertTrue(testObj.getDesc().equals("A large, double doorway emblazoned with a golden star in the center. You can make out an octagonal keyhole on each door."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Staircase");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Staircase"));

                assertTrue(testObj.getDesc().equals("A staircase leading upwards with red carpet on its steps. It also has golden rails that loop and sway into intricate designs."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Spiral_Staircase");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Spiral_Staircase"));

                assertTrue(testObj.getDesc().equals("A spiral stairway with stone steps leading down into a dark cellar."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Spruce_Door");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Spruce_Door"));

                assertTrue(testObj.getDesc().equals("A small, plain spruce door that appears unlocked."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Bookshelf");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Bookshelf"));

                assertTrue(testObj.getDesc().equals("The bookshelf sits in the corner of the gallery, packed with books. You can see a golden book sticking out from the others. One of the vials atop the shelf is filled with a green potion."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Gold_Book");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Gold_Book"));

                assertTrue(testObj.getDesc().equals("As you pull the golden book from the shelf to inspect it, you find that there is a piece of parchment inserted in the cover."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Blank_Frame");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Blank_Frame"));

                assertTrue(testObj.getDesc().equals("You can see a white canvas behind the frame with a small lump in it. You could probably cut into it with something sharp."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Statue");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Statue"));

                assertTrue(testObj.getDesc().equals("Now that you can see clearly, you recognize the image of a kneeling gargoyle wielding a spear. The statue seems to have a tear-shaped slot at its base."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Rug");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Rug"));

                assertTrue(testObj.getDesc().equals("You can see a green striped rug, but oddly, it is nailed down to the floor."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Wall_Mount");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Wall_Mount"));

                assertTrue(testObj.getDesc().equals("A mount supported by the room's southern wall. You can see a shield attached."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            },
            
            () -> {

                Obj testObj = ReadData.readObj("Steps");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Steps"));

                assertTrue(testObj.getDesc().equals("The steps of the staircase are tiled. They almost seem to stretch into infinity."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            },
            
            () -> {

                Obj testObj = ReadData.readObj("Steps");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Steps"));

                assertTrue(testObj.getDesc().equals("The steps of the staircase are tiled. They almost seem to stretch into infinity."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Figure");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Figure"));

                assertTrue(testObj.getDesc().equals("You've finally found the mysterious wizard you've been looking for, but he appears uninterested in conversation."));

                assertTrue(testObj.getType().equals("Enemy"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Hallway");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Hallway"));

                assertTrue(testObj.getDesc().equals("The hallway at the top of the stairs is obscured by the darkness."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Left_Mirror");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Left_Mirror"));

                assertTrue(testObj.getDesc().equals("This mirror is to the left on the east wall."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Center_Mirror");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Center_Mirror"));
                
                assertTrue(testObj.getDesc().equals("This mirror is in the center of the east wall."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Right_Mirror");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Right_Mirror"));

                assertTrue(testObj.getDesc().equals("This mirror is to the right on the east wall."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Earth_Sculpt");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Earth_Sculpt"));

                assertTrue(testObj.getDesc().equals("An emerald-green sculpture of a rock formation. There is a gem-shaped slot at the base of its pedestal."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Fire_Sculpt");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Fire_Sculpt"));

                assertTrue(testObj.getDesc().equals("A crimson sculpture of a roaring flame. There is a gem-shaped slot at the base of its pedestal."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Wind_Sculpt");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Wind_Sculpt"));

                assertTrue(testObj.getDesc().equals("A cyan sculpture of a cloud. There is a gem-shaped slot at the base of its pedestal."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }, 

            () -> {

                Obj testObj = ReadData.readObj("Water_Sculpt");

                assertNotNull(testObj);

                assertTrue(testObj.getName().equals("Water_Sculpt"));

                assertTrue(testObj.getDesc().equals("A deep blue sculpture of a crashing wave. There is a gem-shaped slot at the base of its pedestal."));

                assertTrue(testObj.getType().equals("BG_Entity"));
                
            }
            
        );

        assertAll("Invalid entity input", 

            () -> {

                Obj testObj = ReadData.readObj("Dummy");

                assertNull(testObj);

            }

        );

    }

}
