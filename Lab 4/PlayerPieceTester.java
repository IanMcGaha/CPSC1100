//Ian McGaha
//SLY991


public class PlayerPieceTester
{
    /**
* Main Method to run tests for all methods and constructors
*/
public static void main(String[] args) {
//create a PlayerPiece object
PlayerPiece piece01 = new PlayerPiece();

//Testing that the 1st constructor gets the right value
System.out.println("Testing the 1st constructor");
System.out.println("----------------------------");
System.out.println("Current/Total HP = " +
piece01.getCurrentHealth() + "/" +
piece01.getMaxHealth());
//expected results to compare to 
System.out.println("Expected 100/100");

//Test to see if correct Piece name
System.out.println("Piece name = " 
+ piece01.getPieceName());
System.out.println("Expected = No name");

//Test to see if correct Piece type
System.out.println("Piece type = " 
+ piece01.getPieceType());
System.out.println("Expected = Human");

//Test to see if in correct position
System.out.println("X,Y position = (" +
piece01.getLocX() + "," +
piece01.getLocY() + ")");
System.out.println("Expected (7,8)");

//Test to see if piece has correct attack power
System.out.println("Attack Power = " +
piece01.getAttackPower());
System.out.println("Expected = 25");

//Test to see if piece has correct defense power
System.out.println("Defense Power = " +
piece01.getDefensePower());
System.out.println("Expected = 20");

//Test to see if piece has correct 
//current and max special power
System.out.println("Current/Total Special Power = " +
piece01.getCurrentSpecialPower() + "/" +
piece01.getMaxSpecialPower());
System.out.println("Expected 50/50");

PlayerPiece TestPiece = new PlayerPiece("No Name", "Human"
, 100, 100, 7, 8, 25, 20, 50, 50);

System.out.println("");
System.out.println("Testing the 2nd constructor");
System.out.println("----------------------------");
//Test to see that current and max health are correct
System.out.println("Current/Total HP = " +
TestPiece.getCurrentHealth() + "/" +
TestPiece.getMaxHealth());
//expected results to compare to 
System.out.println("Expected 100/100");

//Test to see if correct Piece name
System.out.println("Piece name = " 
+ TestPiece.getPieceName());
System.out.println("Expected = No name");

//Test to see if correct Piece type
System.out.println("Piece type = " 
+ TestPiece.getPieceType());
System.out.println("Expected = Human");

//Test to see if in correct position
System.out.println("X,Y position = (" +
TestPiece.getLocX() + "," +
TestPiece.getLocY() + ")");
System.out.println("Expected (7,8)");

//Test to see if piece has correct attack power
System.out.println("Attack Power = " +
TestPiece.getAttackPower());
System.out.println("Expected = 25");

//Test to see if piece has correct defense power
System.out.println("Defense Power = " +
TestPiece.getDefensePower());
System.out.println("Expected = 20");

//Test to see if piece has correct 
//current and max special power
System.out.println("Current/Total Special Power = " +
TestPiece.getCurrentSpecialPower() + "/" +
TestPiece.getMaxSpecialPower());
System.out.println("Expected 50/50");

//Testing the move methods
System.out.println("Testing the Move methods");
System.out.println("----------------------------");

System.out.println("Original X,Y position = (" +
TestPiece.getLocX() + "," +
TestPiece.getLocY() + ")");
System.out.println("");

TestPiece.moveUp();     //Moving piece up (y+1)
System.out.println("y after moving up = "
 + TestPiece.getLocY());
System.out.println("Expected = 9");
 
TestPiece.SetLocXY(7,8);  //resetting piece to (7,8)
TestPiece.moveDown();    //moving piece down (y-1)
System.out.println("y after moving down = "
 + TestPiece.getLocY());
System.out.println("Expected = 7"); 
 
TestPiece.SetLocXY(7,8);   //resetting piece to (7,8)
TestPiece.moveLeft();  //moving piece left (x-1)
System.out.println("x after moving left = "
 + TestPiece.getLocX());
System.out.println("Expected = 6");
 
TestPiece.SetLocXY(7,8);  //resetting piece to (7,8)
TestPiece.moveRight();    //moving piece right (x+1)
System.out.println("x after moving right = "
 + TestPiece.getLocX());
System.out.println("Expected = 8");

//testing my XY setter to see if XY are at (7,8)
TestPiece.SetLocXY(7,8);
System.out.println("X,Y position = (" +
TestPiece.getLocX() + "," +
TestPiece.getLocY() + ")");

System.out.println("Testing the deduction and addition methods");
System.out.println("----------------------------");

//starting health
System.out.println("Beginning current health = " 
+ TestPiece.getCurrentHealth());
//health I am adding
TestPiece.addHealth(10);
//testing the method
System.out.println("New health after adding 10 hp = " 
+ TestPiece.getCurrentHealth());
//expected value
System.out.println("Expected value is 110");
//using a setter to change health back to 100
TestPiece.setCurrentHealth(100);
//Using deduct method to take away 10 hp
TestPiece.deductHealth(10);
System.out.println("New health after deducting 10 hp = " 
+ TestPiece.getCurrentHealth());
//expected value
System.out.println("Expected value is 90");


}
}