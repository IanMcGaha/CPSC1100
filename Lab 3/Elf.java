//Ian McGaha
//SLY991
public class Elf extends PlayerPiece
{
//instance variables for Elf magic stats
private int maxMagic = 50;
private int currentMagic = 50;

//Methods to get magic stats
public int getMaxMagic()
{
    return maxMagic;
}

public int getCurrentMagic()
{
    return currentMagic;
}   

public void setMaxMagic(int maxM)
    	{
        //set maxMagic to value received as a parameter,
	// maxM
	maxMagic = maxM; //refers to maxMagic instance var
    	}
    	
public void setCurrentMagic(int currentM)
    	{
        //set currentMagic to value received as a parameter,
	// currentM
	currentMagic = currentM; //refers to currentMagic instance var
    	}    	    	
}