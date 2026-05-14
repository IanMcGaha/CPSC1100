//Ian McGaha
//SLY991
public class Dwarf extends PlayerPiece
{
//instance variables for Dwarf strength stats
private int maxStrength = 50;
private int currentStrength = 50;

//Methods to get strength stats
public int getMaxStrength()
{
    return maxStrength;
}

public int getCurrentStrength()
{
    return currentStrength;
}   

public void setMaxStrength(int maxSt)
    	{
        //set maxStrength to value received as a parameter,
	// maxSt
	maxStrength = maxSt; //refers to maxStrength instance var
    	}

public void setCurrentStrength(int currentSt)
    	{
        //set currentStrength to value received as a parameter,
	// currentSt
	currentStrength = currentSt; //refers to currentStrength instance var
    	}    	    	
}