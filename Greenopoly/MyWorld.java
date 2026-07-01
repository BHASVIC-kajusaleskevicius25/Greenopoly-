import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 800, 1); 
        prepare();
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Slot1 slot1 = new Slot1();
        addObject(slot1,150,57);
        Slot10 slot10 = new Slot10();
        addObject(slot10,750,395);
        Slot11 slot11 = new Slot11();
        addObject(slot11,750,510);
        Slot12 slot12 = new Slot12();
        addObject(slot12,750,625);
        Slot13 slot13 = new Slot13();
        addObject(slot13,750,740);
        Slot14 slot14 = new Slot14();
        addObject(slot14,650,740);
        Slot15 slot15 = new Slot15();
        addObject(slot15,550,740);
        Slot16 slot16 = new Slot16();
        addObject(slot16,450,740);
        Slot17 slot17 = new Slot17();
        addObject(slot17,350,740);
        Slot18 slot18 = new Slot18();
        addObject(slot18,250,740);
        Slot19 slot19 = new Slot19();
        addObject(slot19,150,740);
        Slot2 slot2 = new Slot2();
        addObject(slot2,250,57);
        Slot20 slot20 = new Slot20();
        addObject(slot20,50,740);
        Slot21 slot21 = new Slot21();
        addObject(slot21,50,625);
        Slot22 slot22 = new Slot22();
        addObject(slot22,50,510);
        Slot23 slot23 = new Slot23();
        addObject(slot23,50,395);
        Slot24 slot24 = new Slot24();
        addObject(slot24,50,280);
        Slot25 slot25 = new Slot25();
        addObject(slot25,50,170);
        Slot26 slot26 = new Slot26();
        addObject(slot26,50,57);
        Slot3 slot3 = new Slot3();
        addObject(slot3,350,57);
        Slot4 slot4 = new Slot4();
        addObject(slot4,450,57);
        Slot5 slot5 = new Slot5();
        addObject(slot5,550,57);
        Slot6 slot6 = new Slot6();
        addObject(slot6,650,57);
        Slot7 slot7 = new Slot7();
        addObject(slot7,750,57);
        Slot8 slot8 = new Slot8();
        addObject(slot8,750,170);
        Slot9 slot9 = new Slot9();
        addObject(slot9,750,320);
        Deck deck = new Deck();
        addObject(deck,294,448);
        addObject(slot9,750,280);
    }
}
