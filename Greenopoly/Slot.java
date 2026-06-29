import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Slot here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Slot extends Actor
{
    /**
     * Act - do whatever the Slot wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int level = 0;
    int cost = 0;
    boolean owned = false;
    Player owner; 
    
    public Slot()
    {
        getImage().scale(100,115);
        setImage(new GreenfootImage(100,115));
        
    }
    
    public void act()
    {}
    public int getLevel(){
        return this.level;
    }
    public int getCost(){
        return this.cost;
    }
    public boolean getOwned(){
        return this.owned;
    }
    public Player getOwner(){
        return this.owner;
    }
    public int getSlotX(){
        return this.getX();
    }
    public int getSlotY(){
        return this.getY();
    }
}
