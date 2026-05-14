
public class Troll extends PlayerPiece
{

//instance variables for Troll hate stats
private int maxHate = 50;
private int currentHate = 50;

//Methods to get hate stats
public int getMaxHate()
{
    return maxHate;
}

public int getCurrentHate()
{
    return currentHate;
}

public void setMaxHate(int maxH)
    	{
        //set maxHate to value received as a parameter,
	// maxH
	maxHate = maxH; //refers to maxHate instance var
    	}

public void setCurrentHate(int currentH)
    	{
        //set currentHate to value received as a parameter,
	// currentHate
	currentHate = currentH; //refers to currentHate instance var
    	}      
}

