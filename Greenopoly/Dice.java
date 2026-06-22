import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Dice here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Dice extends Actor
{
    int dice1;
    int dice2;
    int value;
    boolean doubleRoll = false;
    /**
     * Act - do whatever the Dice wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        roll();
    }
    public int getValue(){
        return value;
    }
    public boolean doubleRoll(){
        return this.doubleRoll;
    }
    private void roll(){
        dice1= Greenfoot.getRandomNumber(6);
        dice2= Greenfoot.getRandomNumber(6);
        if(dice1==dice2){
            doubleRoll = true;
        }
        value= dice1+dice2;
    }
}
