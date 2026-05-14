import java.util.Scanner;

//Ian McGaha
//SLY991
public class InputAnalyzer
{
    // instance variables
    private int a;
    private int b;
    private String c;
    private int d;
    private int e;
    private int f;
    private int oddNumbers;
    private int evenNumbers;
    //method to find small or large numbers
    public void findSmallLarge(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Let's find small and large numbers! ");

        while(d==0){
            System.out.print("Enter two integers! ");
            a = scanner.nextInt();
            b = scanner.nextInt();
            System.out.println("The largest integer is " + Math.max(a,b));
            System.out.println("The smallest integer is " + Math.min(a,b));
            System.out.println("Enter 'Q' if you would like to exit ");
            System.out.println("Enter 'Y' if you would like to continue ");
            if(scanner.next().charAt(0) == 'Q'){
                break;

            }
        }

    }
    //method to count the amount of even or odd numbers
    public void countEvenOdd(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Let's count odd and even numbers! ");

        while(d==0){
            System.out.println("enter an integer! ");
            a = scanner.nextInt();
            if(a%2==0){
                evenNumbers++;
                System.out.println("The number of even numbers entered is: " + evenNumbers);
                System.out.println("The number of odd numbers entered is: " + oddNumbers);
                System.out.println("Enter 'Q' if you would like to exit ");
                System.out.println("Enter 'Y' if you would like to continue ");
            }
            else{

                oddNumbers++;
                System.out.println("The number of even numbers entered is: " + evenNumbers);
                System.out.println("The number of odd numbers entered is: " + oddNumbers);
                System.out.println("Enter 'Q' if you would like to exit ");
                System.out.println("Enter 'Y' if you would like to continue ");
            }
            if(scanner.next().charAt(0) == 'Q'){
                break;
            }
        }
    }
    //method to find the cumulative total of a series of numbers
    public void cumulativeTotal(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Let's get cumulative totals! ");
        while(d==0){
            System.out.println("enter 4 integers! ");
            a = scanner.nextInt();
            b = scanner.nextInt();
            e = scanner.nextInt();
            f = scanner.nextInt();

            System.out.println("Cumulative total is " + a + " " + (a+b) +" " + (a+b+e)
                + " " + (a+b+e+f));
            System.out.println("Enter 'Q' if you would like to exit ");
            System.out.println("Enter 'Y' if you would like to continue ");
            if(scanner.next().charAt(0) == 'Q'){
                break;
            }

        }

    }
    //method to find adjacent duplicates
    public void findAdjDuplicates(){
        //instance variable
        int input = 0;
        //scanner util
        Scanner in = new Scanner(System.in);
        while (in.hasNextInt())
        {
            System.out.println("enter integers! ");
            int previous = input;
            input = in.nextInt();
            
            if (input == previous)
            {

                System.out.println(previous);
            }
            System.out.println("Enter 'Q' if you would like to exit ");
            System.out.println("Enter 'Y' if you would like to continue ");
            if(in.next().charAt(0) == 'Q'){
                break;
            }
        }
    }
    
        

    

}
