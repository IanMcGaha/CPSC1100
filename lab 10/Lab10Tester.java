import java.util.Scanner;
//Ian McGaha
//SLY991

public class Lab10Tester {
/*
  Place the following enum type into Your CarSimulator class 
You can see how this
  was done for you in the TaxReturn.java file For it's enum 
type.
  // enum for Task03 public static enum GearShift { P, N, D, 
ONE, TWO, THREE, R };
*/
public static void main(String[] args) {
//constructing new tax return object to test single income > 32,000
TaxReturn tr = new TaxReturn(50000, 
TaxReturn.FilingStatus.SINGLE);
System.out.println("Task 1");
System.out.println("-------");
System.out.println("Income tax is $"+tr.getTax());
//((4400)+((50,000 - 32,000)*.25)) = 8,900.0
System.out.println("Expected income tax is $8900.0");
System.out.println("");
//setting income to fall into the previous single tax bracket (income > 8000)
tr.setIncome(23000);

System.out.println("Income tax is $"+tr.getTax());
//((800)+((23,000-8,000)*0.15)) = 3,050.0
System.out.println("Expected income tax is $3050.0");
System.out.println("");
//setting income to fall into the previous single tax bracket (income < 8000)
tr.setIncome(7000);

System.out.println("Income tax is $"+tr.getTax());
//7,000 *.10 = 700
System.out.println("Expected income tax is $700.0");
System.out.println("");

//Now I will test when your filing status is married 
//first I need to change status to married
tr.setFilingStatus(TaxReturn.FilingStatus.MARRIED);
//now i need to test the income > 64,000 bracket
//I will set the income higher than 64,000
tr.setIncome(75000);

//now we will use the getTax method
//((8,800)+((75,000 - 64,000)*.25)) = 11,550
System.out.println("Income tax is $"+tr.getTax());
System.out.println("Expected income tax is $11550.0");
System.out.println("");
//now i need to test the income > 16,000 bracket
//I will set the income higher than 16,000
tr.setIncome(32000);

//now we will use the getTax method
//((1600)+((32,000 - 16,000)*.15)) = 4000
System.out.println("Income tax is $"+tr.getTax());
System.out.println("Expected income tax is $4000.0");
System.out.println("");
//now i need to test the income < 16,000 bracket
//I will set the income less than 16,000
tr.setIncome(15000);

//now we will use the getTax method
//((15,000)*.10) = 1500
System.out.println("Income tax is $"+tr.getTax());
System.out.println("Expected income tax is $1500.0");
System.out.println("");


//Task 2

System.out.println("Task 2");
System.out.println("-------");
//Create scanner to ask for PIN
Scanner PINPAD = new Scanner(System.in);
System.out.print("Please enter PIN: ");

//Using constructor to create an object that will take result from scanner
AutomaticTeller ATM = new AutomaticTeller(PINPAD.nextInt());
//method to validate user using PIN on first try
ATM.validateUser();
System.out.println("");

System.out.print("Please enter PIN: ");

//Using constructor to create an object 2 that will take result from scanner
AutomaticTeller ATM2 = new AutomaticTeller(PINPAD.nextInt());
//method to validate user using PIN on second try
ATM2.validateUser();
System.out.println("");

System.out.print("Please enter PIN: ");

//Using constructor to create an object 3 that will take result from scanner
AutomaticTeller ATM3 = new AutomaticTeller(PINPAD.nextInt());
//method to validate user using PIN on third try
ATM3.validateUser();
System.out.println("");

System.out.print("Please enter PIN: ");
//Using constructor to create an object 3 that will take result from scanner
AutomaticTeller ATM4 = new AutomaticTeller(PINPAD.nextInt());
//method to validate user using PIN on third try
ATM4.validateUser();

System.out.println("");
//Task 3
System.out.println("Task 3");
System.out.println("-------");
//Using default CarSimulator constructor
CarSimulator Car = new CarSimulator();
//printing what I get from my method
//public String checkDoors(int leftDashSwitch, int rightDashSwitch,
//int childLock, int masterUnlock, int leftInside, 
//int rightInside, int leftOutside, int rightOutside, GearShift gear)

//when car is not in park
System.out.println("The doors that are open are: " 
+ Car.checkDoors(1,1,0,1,1,1,1,1,CarSimulator.GearShift.D) );
System.out.println("expected doors open: both doors closed");
System.out.println("");
//when car does not have master unlock on
System.out.println("The doors that are open are: " 
+ Car.checkDoors(1,1,0,0,1,1,1,1,CarSimulator.GearShift.P) );
System.out.println("expected doors open: both doors closed");
System.out.println("");
//Car has child lock on and can't open from inside
System.out.println("The doors that are open are: " 
+ Car.checkDoors(0,0,1,1,1,1,0,0,CarSimulator.GearShift.P) );
System.out.println("expected doors open: both doors closed");
System.out.println("");
//Car has child lock off and can open from inside
System.out.println("The doors that are open are: " 
+ Car.checkDoors(0,0,0,1,1,1,0,0,CarSimulator.GearShift.P) );
System.out.println("expected doors open: both doors open");
System.out.println("");
//car is being opened with leftdash
System.out.println("The doors that are open are: " 
+ Car.checkDoors(1,0,0,1,0,0,0,0,CarSimulator.GearShift.P) );
System.out.println("expected doors open: left door open");
System.out.println("");
//right open from right dash
System.out.println("The doors that are open are: " 
+ Car.checkDoors(0,1,0,1,0,0,0,0,CarSimulator.GearShift.P) );
System.out.println("expected doors open: right door open");
System.out.println("");
//right open from right outside
System.out.println("The doors that are open are: " 
+ Car.checkDoors(0,0,0,1,0,0,0,1,CarSimulator.GearShift.P) );
System.out.println("expected doors open: right door open");
System.out.println("");
//left open from left outside
System.out.println("The doors that are open are: " 
+ Car.checkDoors(0,0,0,1,0,0,1,0,CarSimulator.GearShift.P) );
System.out.println("expected doors open: left door open");
System.out.println("");
//car is not being opened with master unlock activated and car in park
System.out.println("The doors that are open are: " 
+ Car.checkDoors(0,0,0,1,0,0,0,0,CarSimulator.GearShift.P) );
System.out.println("expected doors open: both doors closed");
System.out.println("");
//when child lock is on and inside doors do not override outside doors
System.out.println("The doors that are open are: " 
+ Car.checkDoors(0,0,1,1,1,1,1,1,CarSimulator.GearShift.P) );
System.out.println("expected doors open: both doors open");
System.out.println("");


}
}