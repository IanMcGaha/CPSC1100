//Ian McGaha
//SLY991
public class Human extends PlayerPiece
{
//instance variables for human spirit stats
private int maxSpirit = 50;       
private int currentSpirit = 50;   

//Methods to get spirit stats
public int getMaxSpirit()
{
    return maxSpirit;
}

public int getCurrentSpirit()
{
    return currentSpirit;
}

public void setMaxSpirit(int maxS)
    	{
        //set maxSpirit to value received as a parameter,
	// maxS
	maxSpirit = maxS; //refers to maxSpirit instance var
    	}

public void setCurrentSpirit(int currentS)
    	{
        //set currentSpirit to value received as a parameter,
	// currentS
	currentSpirit = currentS; //refers to currentSpirit instance var
    	}    	
}
