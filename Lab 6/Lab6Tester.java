//Ian McGaha
//SLY991
import java.util.Scanner;

public class Lab6Tester
{
    public static void main(String[] args) {
        //8 variables for the primitive types in java
        int int_num = 123;
        byte byte_num = 127;
        short short_num = 128;
        long long_num = 129;
        double double_num = 129.0;
        float float_num = 1.00f;
        char char_letter = 'a';
        boolean boolean_val = false;
        //printing initial values for variables
        System.out.println("The int type variable int_num = " + int_num);
        System.out.println("The byte type variable byte_num = " + byte_num);
        System.out.println("The short type variable short_num = " + short_num);
        System.out.println("The long type variable long_num = " + long_num);
        System.out.println("The double type variable double_num = " + double_num);
        System.out.println("The float type variable float_num = " + float_num);
        System.out.println("The char type variable char_letter = " + char_letter);
        System.out.println("The boolean type variable boolean_val = " + boolean_val);
        //assignment statements to change variable values
        int_num = 50;
        byte_num = -128;
        short_num = -300;
        long_num = 120200202;
        double_num = 1212121.0;
        float_num = 123.000f;
        char_letter = 'b';
        boolean_val = true;
        //printing new values for variables
        System.out.println("");
        System.out.println("new values:");
        System.out.println("The new int type variable int_num = " + int_num);
        System.out.println("The new byte type variable byte_num = " + byte_num);
        System.out.println("The new short type variable short_num = " + short_num);
        System.out.println("The new long type variable long_num = " + long_num);
        System.out.println("The new double type variable double_num = " + double_num);
        System.out.println("The new float type variable float_num = " + float_num);
        System.out.println("The new char type variable char_letter = " + char_letter);
        System.out.println("The new boolean type variable boolean_val = " + boolean_val);
        //Creating constants of the 8 types
        final int int_num2 = 50;
        final byte byte_num2 = 51;
        final short short_num2 = 52;
        final long long_num2 = 53;
        final double double_num2 = 54.0;
        final float float_num2 = 55.00f;
        final char char_letter2 = 'd';
        final boolean boolean_val2 = false;
        //printing initial values for constant variables
        System.out.println("");
        System.out.println("Constants:");
        System.out.println("The constant int type variable int_num2 = " + int_num2);
        System.out.println("The constant byte type variable byte_num2 = " + byte_num2);
        System.out.println("The constant short type variable short_num2 = " + short_num2);
        System.out.println("The constant long type variable long_num2 = " + long_num2);
        System.out.println("The constant double type variable double_num2 = " + double_num2);
        System.out.println("The constant float type variable float_num2 = " + float_num2);
        System.out.println("The constant char type variable char_letter2 = " + char_letter2);
        System.out.println("The constant boolean type variable boolean_val2 = " + boolean_val2);
        //assignment statements to change variable values
        System.out.println("When you try to assign a value " 
            +                 "to a constant, you receive an error.");
        System.out.println("");
        //step 2
        System.out.println("Step 2");
        System.out.println("-------");

        int a = 3;
        int b = 4;
        int c = 5;
        int d = 17;
        // 3 and 4 are added with sum 7
        // 7 is divided by 5 with quotient 1
        System.out.println("(a + b)/ c = "+ (a + b)/ c);
        // 4 is divided by 5 with quotient 0
        // 3 is added to 0 with sum 3
        System.out.println("a + b / c = " + (a + b / c));
        // add 1 to 3
        //print a++
        a++;
        //print new a
        System.out.println("a++ = " + a);
        // subtract 1 from a
        a--;
        //print new a 
        System.out.println("a-- = " + a);
        //add 1 to 3
        System.out.println("a + 1 = " + a + 1);
        //get the remainder of d/c
        //divide 17 by 5 = 3 with a remainder of 2
        System.out.println("d % c = " + d % c);
        //17 and 5 are divided with a quotient of 3
        System.out.println("d / c = " + d / c);
        //get the remainder of d/b
        //divide 17 by 4 = 4 with a remainder of 1
        System.out.println("d % b = " + d % b);
        //17 and 4 are divided with a quotient of 4
        System.out.println("d / b = " + d / b);
        //3 and 17 are divided with a quotient of 0
        // add 17 + 0 + 4
        System.out.println("d + a / d + b = " + d + a / d + b);
        //add 17 and 3 = 20
        //add 17 and 4 = 21
        //divide 20 by 21 with a quotient of 0
        System.out.println("(d + a) / (d + b) = " + (d + a) / (d + b));
        //square root 4 to get 2
        System.out.println("Math.sqrt(b) = " + Math.sqrt(b));
        //find 3 to the power of 4 to get 81
        System.out.println("Math.pow(a, b) = " + Math.pow(a, b));
        // find the abosulte value of -3 which is 3
        System.out.println("Math.abs(-a) = " + Math.abs(-a));
        //find which value a or b is bigger
        //the value of 4 is bigger than 3 
        // 4 is what gets returned
        System.out.println("Math.max(a, b) = " + Math.max(a, b));
        System.out.println("");

        //Step 3 using a scanner util to enter two ints
        System.out.println("Step 3");
        System.out.println("-------");
        //creating scanner
        Scanner in = new Scanner(System.in);
        //enter 2 ints
        System.out.print("Please enter two integers with a space in between them: ");

        int x = in.nextInt();                  //assigning x
        System.out.println("x = " + x);        //print x

        int y = in.nextInt();                  //assigning y
        System.out.println("y = " + y);        //print y

        //print out smaller value with Math.min method
        System.out.println("The smaller value of the two integers is "+ Math.min(x,y));
        System.out.println("");

        //step 4 paste code
        System.out.println("Step 4");
        System.out.println("-------");

        /* double milk = 5.5; // gallons
        double jarCapacity = 0.75; // gallons
        int completelyFilledJars = milk / jarCapacity;
        System.out.println("Number of Filled Jars: " + completelyFilledJars); */

        //there is loss of precision with converting double to integer data types
        //to fix this change data type of completely filled jars to double

        //defing variable with type double
        double milk = 5.5; // gallons
        double jarCapacity = 0.75; // gallons
        double completelyFilledJars = milk / jarCapacity;

        //print explanation of why using int with 2 doubles is wrong
        System.out.println("If you convert the quotient of two double types to a integer type, "
            +"you will lose the decimal precision.");
        System.out.println("In order to ensure maximum precision, "
            + "the result of dividing two double data types should also be a double data type."); 

        //print number of filled jars with correct accuracy
        System.out.println("Number of Filled Jars: " + completelyFilledJars); 
        System.out.println("");

        //step 5.1 paste code and make variables constant
        System.out.println("Step 5");
        System.out.println("-------");

        //defining constants
        final double yards = 3.5;
        final double feet = yards * 3;
        final double inches = feet * 12;

        //STEP 5.2 we're fixing the print function because it lacks spaces and look jumbled
        System.out.println(yards + " yards = " + feet + " feet");
        System.out.println(yards + " yards = " + inches + " inches");
        System.out.println("");

        //Step 6 using the ++ and -- methods which add and subtract 1 from a variable
        System.out.println("Step 6");
        System.out.println("-------");
        int newX = 10;
        int newY = -3;

        //adding 1 to newY with 1st method
        newX = newX +1;

        System.out.println("X after adding 1 to it is " + newX);

        //adding 1 to newY with ++ method
        newY++;
        System.out.println("Y after adding 1 to it is " + newY);
        System.out.println("");

        //Step 7.1 
        /*
        double PMT = 10000.0;
        double i = .08;
        int n = 20;
        System.out.println("You should get the value: 106035.99. ");
        double PVANN = (PMT * ((((Math.pow((1+i),(n-1)))-1)/i)/((Math.pow((1+i),(n-1)))+1))); 
        System.out.println("The present value of annuity is " + PVANN); */

        //step 7.2 Use a scanner to allow users to input values for pmt, i, and n
        System.out.println("Step 7");
        System.out.println("-------");

        //creating scanner to allow input
        Scanner in2 = new Scanner(System.in);
        //periodic amount input
        System.out.print("Please enter periodic payment amount: ");
        double PMT = in2.nextDouble();
        //interest rate amount input
        System.out.print("Please enter interest rate in decimal form (ex: 0.08): ");
        double i = in2.nextDouble();
        //number of years input
        System.out.print("Please enter number of years: ");
        int n = in2.nextInt();
        //print the present value of annuity
        double PVANN = (PMT * ((((Math.pow((1+i),(n-1)))-1)/i)/Math.pow((1+i),(n-1))+1)); 
        System.out.println("The present value of annuity is " + PVANN);

        //Step 8.1 using a print statement to see what's wrong with variables
        System.out.println("");
        System.out.println("Step 8");
        System.out.println("-------");

        //variables with incorrect data type
        int age1 = 18;
        int age2 = 35;
        int age3 = 50;
        int age4 = 44;
        double averageAge = (age1 + age2 + age3 + age4) / 4;
        //print incorrect avg
        System.out.println("the flawed average age: " + averageAge);

        //the output is 36.0 years old
        //this is incorrect it should be 36.75
        //this is occuring because the data types are ints
        System.out.println("This output is incorrect because the data types of the variables are integers");
        System.out.println("I am going to fix this problem by making them type double.");
        //changing data types to double
        double newAge1 = 18;
        double newAge2 = 35;
        double newAge3 = 50;
        double newAge4 = 44;
        double newAverageAge = (newAge1 + newAge2 + newAge3 + newAge4) / 4;
        System.out.println("the correct average age: " + newAverageAge);

        //step 9.1
        System.out.println("");
        System.out.println("Step 9");
        System.out.println("-------");
        //find output of following code
    
        double probability = 8.70;
        int percentage = (int) (100 * probability);
        System.out.println("The incorrect percentage is: " + percentage + "%");
        //the output is 869%
        
        //step 9.2
        System.out.println("To get correct percentage, we need to put" + 
        " probability/100 and change the data type for percentage to double");
        System.out.println("We also need to use Math.round to round off the percentage");
               
        //turning probability into a proper decimal
        probability = probability/100;
        //converting percentage to a double type
        double percentage1 = (100 * probability) ;
        //printing out the correct percentage with rounding 
        System.out.println("The correct percentage is: " + Math.round(percentage1) + "%");
        //this output is 9%
        
        //step 10
        System.out.println("");
        System.out.println("Step 10");
        System.out.println("-------");
        
        String inputString = "The quick brown fox jumps over the lazy dog";
        
        //Using substrings to get characters
        String T = inputString.substring(0,1);        
        String E = inputString.substring(2,3);
        String MP = inputString.substring(22,24);
        String U = inputString.substring(5,6);
        String S = inputString.substring(24,25);
        String space = inputString.substring(3,4);
        String F = inputString.substring(16,17);
        String G = inputString.substring(42);
        String I = inputString.substring(6,7);
        String t = inputString.substring(31,32);
        //using concatenation to put the words together
        String outputString = T+E+MP+U+S+space+F+U+G+I+t;
        //printing outputString
        System.out.println("The output string is " + outputString);
    }
}
