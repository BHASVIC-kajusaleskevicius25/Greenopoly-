import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Deck here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Deck extends Actor
{
    int randomAns = 0;
    int randomMoney = 0;
    int extraMoney = 0;
    int lostMoney = 0;
    int moneyChange = 0;
    /**
     * Act - do whatever the Deck wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        // Add your action code here.
    }
    public void generate()
    {
        randomAns = Greenfoot.getRandomNumber(1);
        randomMoney = Greenfoot.getRandomNumber(5);

    }
    public void lottery()
    {
        if (randomAns==1)
        {
            System.out.println("You have won the lottery");
            extraMoney = randomMoney * 100;
            if (extraMoney == 0)
            {
                extraMoney = 100;
            }
        }
        else
        {
            System.out.println(" You have lost the lottery");
            lostMoney = randomMoney * 100;
            if (lostMoney == 0)
            {
                lostMoney = 100;
            }
        }
    }
    public void changeTotal()
    {
        moneyChange = extraMoney-lostMoney;
        
    }
}
