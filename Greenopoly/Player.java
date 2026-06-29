import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Write a description of class Player here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */

public class Player extends Actor
{   
    /**
     * Act - do whatever the Player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public int move(int roll, int slot)
    {
        int newSlot = slot;
        for(int x=1;x<roll;x++)
        {
           newSlot = slot + 1;
           if(newSlot == 26)
           {
               newSlot = 1;
           }
        }
        Slot theSlot = getWorld().getObjects(Slot.class).get(newSlot);
        int slotX = theSlot.getSlotX();
        int slotY = theSlot.getSlotY();
        this.setLocation(slotX, slotY);
        return newSlot;
    }
        
    public void act()
    {   
        Dice dice = getWorld().getObjects(Dice.class).get(0);
        int roll = dice.getValue();
    }
}
