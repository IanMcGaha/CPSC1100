import java.util.Scanner;


public class AutomaticTeller
{
    // instance variables - PIN and attempts made
    private int PIN;
    private int attempts = 1;

    public AutomaticTeller(int PIN){
        this.PIN = PIN;
    }

    public void validateUser(){
        //create loop so that we can repeadtly ask for a pin number until it is correct
        //or too many attempts were made
        while(attempts < 3){//start loop until attempts = 3
            
            if (PIN == 1234){
                System.out.println("Your PIN is correct");
                break;//break out of loop
            }
            else {//wrong pin number is used
                attempts++;   //add an attempt for every wrong input
                Scanner PINPAD = new Scanner(System.in); //inserting scanner object
                System.out.println("Your PIN is incorrect");
                System.out.print("Please enter PIN again: "); //query for another attempt
                PIN = PINPAD.nextInt();
            }
            
            
            if(attempts == 3){//final attempt
                if(PIN == 1234){//if correct give them access
                System.out.println("Your PIN is correct");
            }
                else{//if incorrect block them 
                    System.out.println("Your bank card is blocked");
                    }
                }
            }
        }
    }

