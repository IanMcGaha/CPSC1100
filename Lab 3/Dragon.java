
public class Dragon extends PlayerPiece
{
//instance variables for dragon fire stats
private int maxFire = 50;
private int currentFire = 50;

//Methods to get fire stats
public int getMaxFire()
{
    return maxFire;
}

public int getCurrentFire()
{
    return currentFire;
}

public void setMaxFire(int maxF)
    	{
        //set maxFire to value received as a parameter,
	// maxF
	maxFire = maxF; //refers to maxFire instance var
    	}

public void setCurrentFire(int currentF)
    	{
        //set currentFire to value received as a parameter,
	// currentF
	currentFire = currentF; //refers to currentFire instance var
    	}      
}
