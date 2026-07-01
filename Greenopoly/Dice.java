import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Write a description of class Dice here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Dice extends Actor
{   
    int randomRoll = 0;
    public void act()
    {
        
    }
    public int getValue()
    {
        randomRoll = Greenfoot.getRandomNumber(12);
        return randomRoll;
    }
}
