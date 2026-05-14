import java.util.Scanner;

/**
 * Write a description of class Lab11Tester here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Lab11Tester
{
    // instance variables - replace the example below with your own
    public static void main(String[]args){
        //creating LoopsComputer object 
        LoopsComputer Loop = new LoopsComputer();
        //testing LoopsComputer methods
        System.out.println(Loop.computeEvenSum());
        System.out.println("expected: 2550");
        System.out.println(Loop.computeSquareSum());
        System.out.println("expected: 338350");
        Loop.printPowers();
        System.out.println(Loop.oddSum(1,9));
        System.out.println("expected: 25");
        InputAnalyzer Input = new InputAnalyzer();
        
        //testing InputAnalyzer methods
        Input.findSmallLarge();
        
        Input.countEvenOdd();
        
        Input.cumulativeTotal();
        
        Input.findAdjDuplicates();
        Scanner in = new Scanner(System.in);
        
        System.out.println("please give a string: ");
        //creating StringManipulator object
        StringManipulator manipulate = new StringManipulator(in.nextLine());
        //testing StringManipulator methods1
        manipulate.printUpper();
        manipulate.printEveryOther();
        manipulate.vowelsToUnderscore();
        
    }
}
