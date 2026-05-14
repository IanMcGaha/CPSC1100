//Ian McGaha
//SLY991
public class PlayerPiece
{
//comments to the right of each instance variable indicate the
//initial values that you will set in the no argument constructor
// instance variables
private String pieceName; //"no name"
private String pieceType; //"human"
private int currentHealth; //100
private int maxHealth; //100
private int locX;  //7
private int locY;  //8
private int attackPower; //25
private int defensePower; //20
private int currentSpecialPower; //50
private int maxSpecialPower; //50
/**
* No Argument constructor for objects of class PlayerPiece
*/
public PlayerPiece()
{
    //Initializing variables for no arg constructor
pieceName = "No name"; //"no name"
pieceType = "Human"; //"human"
currentHealth = 100; //100
maxHealth = 100; //100
locX = 7;  //7
locY = 8;  //8
attackPower = 25; //25
defensePower = 20; //20
currentSpecialPower = 50; //50
maxSpecialPower = 50; //50    
}

/**
* Argument constructor for objects of class PlayerPiece
*/
public PlayerPiece(String name, String type, int curH, int maxH, int 
x, int y,
int atkP, int defP, int curSP, int maxSP) {
//initializing variables for 2nd constructor
pieceName = name;
pieceType = type;
currentHealth = curH;
maxHealth = maxH;
locX = x;
locY = y;
attackPower = atkP;
defensePower = defP;
currentSpecialPower = curSP;
maxSpecialPower = maxSP;
    }
  //Methods for setters,mutators, and getters are below  
/**
 * get method for max health
 */
public int getMaxHealth() {
return maxHealth;
}

/**
 * get method for current health
 */
public int getCurrentHealth() {
return currentHealth;
}

/**
 * get method for x position
 */
public int getLocX() {
return locX;
}

/**
 * get method for y position
 */
public int getLocY() {
return locY;
}

/**
 * get method for attack power
 */
public int getAttackPower() {
return attackPower;
}

/**
 * get method for defense power
 */
public int getDefensePower() {
return defensePower;
}

/**
 * method to move up on the y axis
 */
public void moveUp() {
locY += 1;
}

/**
 * method to move down on the y axis
 */
public void moveDown() {
locY -= 1;
}

/**
 * method to move left on the x axis
 */
public void moveLeft() {
locX -= 1;
}

/**
 * method to move right on the x axis
 */
public void moveRight() {
locX += 1;
}

/**
 * set method for max special power
 */
public void setMaxSpecialPower(int maxS) {
maxSpecialPower= maxS;
}

/**
 * set method for current special power
 */
public void setCurrentSpecialPower(int curS) {
currentSpecialPower = curS;
}

/**
 * get method for max special power
 */
public int getMaxSpecialPower() {
return maxSpecialPower;
}

/**
 * get method for current special power
 */
public int getCurrentSpecialPower() {
return currentSpecialPower;
}

/**
 * get method for piece type 
*/
public String getPieceType() {
return pieceType;
}

/**
 * get method for piece name
 */
public String getPieceName() {
return pieceName;
}

/**
 * set method for piece type
 */
public void setPieceType(String type) {
pieceType = type;
}

/**
 * set method for piece name
 */
public void setPieceName(String name) {
pieceName = name;
}

/**
 * Creating a method to set xy coordinates
 */
public void SetLocXY(int x, int y){
locX = x;
locY = y;    
}

/**
 * Method to set current health
 */
public void setCurrentHealth(int curH){
    currentHealth = curH;
}

/**
 * Method to deduct current health by amount (amt)
 */
public void deductHealth(int amt){
    currentHealth -= amt;
}

/**
 * Method to add current health by amount (amt)
 */
public void addHealth(int amt){
    currentHealth += amt;
}

}