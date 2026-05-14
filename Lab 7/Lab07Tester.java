//ian McGaha
//SLY991
import java.util.Scanner;
public class Lab07Tester
{
    public static void main(String[] args) {
        //task01
        //creating new paper with constructor
        System.out.println("Task 1");
        System.out.println("-------");
        Paper paper1 = new Paper(8.2 , 5.3);
        //printing with get methods and printf
        //get width in mil
        System.out.printf("The width of the paper in millimeters is: %.2f"
        ,paper1.getWidthInMillimeters());
        System.out.println("");
        
        //get width in inch
        System.out.printf("The width of the paper in inches is: %.2f"
        ,paper1.getWidthInInches());
        System.out.println("");
        
        //get height in mil
        System.out.printf("The height of the paper in millimeters is: %.2f"
        ,paper1.getHeightInMillimeters());
        System.out.println("");
        
        //get height in inch
        System.out.printf("The height of the paper in inches is: %.2f"
        ,paper1.getHeightInInches());
        System.out.println("");
        System.out.println("");
        
        //task02
        //creating scanner object to get integers x,y
        System.out.println("Task 2");
        System.out.println("-------");
        Scanner in = new Scanner(System.in);
        System.out.print("Please enter two integers with a space in between them: ");

        int x = in.nextInt();                  //assigning x
        

        int y = in.nextInt();                  //assigning y
        
        //creating number calculator object
        NumberCalculator numCalc1 = new NumberCalculator(x,y);
        
        //print sum
        System.out.printf("%-35s %20d","The sum of the integers is: "
        ,numCalc1.getSum());
        System.out.println("");
        
        //print difference
        System.out.printf("%-35s %20d","The difference of the integers is: "
        ,numCalc1.getDifference());
        System.out.println("");
        
        //print product
        System.out.printf("%-35s %20d","The product of the integers is: "
        ,numCalc1.getProduct());
        System.out.println("");
        
        //print average
        System.out.printf("%-35s %20.2f","The average of the integers is: "
        ,numCalc1.getAverage());
        System.out.println("");
        
        //print distance
        System.out.printf("%-35s %20d","The distance of the integers is: "
        ,numCalc1.getDistance());
        System.out.println("");
        
        //print maximum
        System.out.printf("%-35s %20d","The maximum of the integers is: "
        ,numCalc1.getMaximum());
        System.out.println("");
        
        //print minimum
        System.out.printf("%-35s %20d","The minimum of the integers is:"
        ,numCalc1.getMinimum());
        System.out.println("");
        System.out.println("");
        
        //task03
        //create scanner object to prompt users to enter gas,mpg, cost of gas
        //you could use the previous scanner but I made a new one because its a new task
        System.out.println("Task 3");
        System.out.println("-------");
        Scanner in2 = new Scanner(System.in);
        
        System.out.print("Please enter how many gallons of gas you have: ");
        //scanner gives constructor amount of gas
        double gas = in2.nextDouble();
        
        System.out.print("Please enter how many miles you get per gallon of gas: ");
        //scanner gives constructor mpg
        double mpg = in2.nextDouble();
        
        System.out.print("Please enter how much a gallon of gas costs: ");
        //scanner gives constructor cost of gas
        double $gas = in2.nextDouble();
        
        CarSimulator hondaAccord = new CarSimulator(gas,mpg,$gas);
        //print cost per 100 miles
        System.out.printf("%-35s %10.2f","The cost per 100 miles is: "
        ,hondaAccord.getCostPer100Miles());
        System.out.print(" dollars");
        System.out.println("");
        
        //print distance till empty
        System.out.printf("%-35s %10.2f","The distance till empty is: "
        ,hondaAccord.getDistance());
        System.out.print(" miles");
        System.out.println("");
        System.out.println("");

        //task04
        //use scanner to get Cmin Cmax and frequency
        System.out.println("Task 4");
        System.out.println("-------");
        
        System.out.print("Please enter frequency: ");
        //scanner gives constructor frequency
        double freq = in2.nextDouble();
        
        System.out.print("Please enter Cmin: ");
        //scanner gives constructor Cmin
        double Cmin = in2.nextDouble();
        
        System.out.print("Please enter Cmax: ");
        //scanner gives constructor Cmax
        double Cmax = in2.nextDouble();
        
        //create tuning circuit object
        TuningCircuit TC1 = new TuningCircuit(freq,Cmin,Cmax);
        
        //print Fmin
        System.out.printf("%-15s %10.2f","The Fmin is: "
        ,TC1.getFMin());
        
        System.out.println("");
        
        //print Fmax
        System.out.printf("%-15s %10.2f","The Fmax is: "
        ,TC1.getFMax());
        
        System.out.println("");
        
    }
}
