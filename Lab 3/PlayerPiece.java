//Ian McGaha
//SLY991
public class PlayerPiece extends BoardPiece
{
    //Instance variables for Pieces
    private int currentHealth = 100;  //Current health of piece
    private int maxHealth = 100;      //Max possible health of piece
    private int locX = 15;            //Position X on the board
    private int locY = 13;            //Position Y on the board
    private int attackPower = 12;     //Attack power of piece
    private int defensePower = 10;    //Defense power of piece
    
    //Method for getting maxHealth
    public int getMaxHealth()
    {
        return maxHealth;
    }
    //Method for getting currentHealth
    public int getCurrentHealth()
    {
        return currentHealth;
    }
    //Method for getting the X position of a piece
    public int getLocX()
    {
        return locX;
    }
    //Method for getting the Y position of a piece
    public int getLocY()
    {
        return locY;
    }
    //Method for getting attackPower of a piece
    public int getAttackPower()
    {
        return attackPower;
    }
    //Method for getting defensePower of a piece
    public int getDefensePower()
    {
        return defensePower;
    }
    //Methods for moving a piece around game board 
    public void moveUp() {
    }
    
    public void moveDown() {
    }
    
    public void moveLeft() {
    }
    
    public void moveRight() {
    }
    

}
