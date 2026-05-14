//Ian McGaha
//SLY991
public class Lab09Tester
{
    public static void main(String[] args){//entry point
        //Task 1
        System.out.println("Task 1");
        System.out.println("________");
        //creating object that accepts int value (2)
        ValueAnalyzer test1 = new ValueAnalyzer(2);
        //print tests
        //testing get method
        System.out.println("x: " + test1.getValue());
        System.out.println("Expected value: 2");
        
        //testing positive if statement from analyzeValue method
        System.out.println("When x is positive: " + test1.analyzeValue());
        System.out.println("Expected value: 1");
        System.out.println("");
        
        
        //testing set method
        //should make value 0
        test1.setValue(0);
        
        //testing get method
        System.out.println("x: " + test1.getValue());
        System.out.println("Expected value: 0");
        
        //testing zero if statement from analyzeValue method
        System.out.println("When x is 0: " + test1.analyzeValue());
        System.out.println("Expected value: 0");
        System.out.println("");
        
        //testing set method
        //should make value -20
        test1.setValue(-20);
        
        //testing negative if statement from analyzeValue method
        System.out.println("x: " + test1.getValue());
        System.out.println("Expected value: -20");
        System.out.println("When x is negative: " + test1.analyzeValue());
        System.out.println("Expected value: -1");
        System.out.println("");

        //Task 2
        System.out.println("Task 2");
        System.out.println("________");
        //creating object that accepts double value .5
        DoubleAnalyzer testDouble = new DoubleAnalyzer(0.5);
        
        //print tests
        //testing get method 
        System.out.println("y: " + testDouble.getValue());
        System.out.println("Expected value: 0.5");
        
        //testing positive if statement from analyzeValue method
        //also testing small if statement
        System.out.println("When y is positive and smaller than 1: ");
        testDouble.analyzeValue();
        System.out.println("Expected print statement: positive and small");
        System.out.println("");
        
        //testing set method
        //should change y to -1000001.0
        
        testDouble.setValue(-1000001.0);
        
        //testing get method 
        System.out.println("y: " + testDouble.getValue());
        System.out.println("Expected value: -1000001.0");
        
        //testing negative if statement from analyzeValue method
        //also testing large if statement
        System.out.println("When y is negative and larger than 1000000: ");
        testDouble.analyzeValue();
        System.out.println("Expected print statement: negative and large");
        System.out.println("");
        
        //testing set method
        //should change y to 0.0
        
        testDouble.setValue(0.0);
        
        //testing get method 
        System.out.println("y: " + testDouble.getValue());
        System.out.println("Expected value: 0.0");
        
        //testing zero if statement from analyzeValue method
        //should also print small since it is less than 1
        System.out.println("When y is 0: ");
        testDouble.analyzeValue();
        System.out.println("Expected print statement: zero and small ");
        System.out.println("");
        
        
        //task 3
        System.out.println("Task 3");
        System.out.println("________");
        
        //creating object that accepts 1 int 
        
        DigitPrinter testDigits = new DigitPrinter(2);
        
        //testing the get method 
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is 2");
        
        //testing digitPrinter method
        //1 digit if less than 10
        //2 digits if greater than or equal 10
        //3 digits if greater than or equal 100
        //4 digits if greater than or equal 1000
        //5 digits if greater than or equal 10000
        //6 digits if greater than or equal 100000
        //7 digits if greater than or equal 1000000
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 1");
        System.out.println("");
        
        //testing set method 
        //should change z to 20
        
        testDigits.setValue(20);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is 20");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 2");
        System.out.println("");
        
        testDigits.setValue(200);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is 200");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 3");
        System.out.println("");
        
        testDigits.setValue(2000);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is 2000");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 4");
        System.out.println("");
        
        testDigits.setValue(20000);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is 20000");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 5");
        System.out.println("");
        
        testDigits.setValue(200000);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is 200000");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 6");
        System.out.println("");
        
        testDigits.setValue(2000000);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is 2000000");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 7");
        System.out.println("");
        
        //Now I want to test to see if negatives with print correctly 
        testDigits.setValue(-2000000);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is -2000000");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 7");
        System.out.println("");
        
        testDigits.setValue(-200000);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is -200000");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 6");
        System.out.println("");
        
        testDigits.setValue(-20000);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is -20000");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 5");
        System.out.println("");
        
        testDigits.setValue(-2000);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is -2000");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 4");
        System.out.println("");
        
        testDigits.setValue(-200);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is -200");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 3");
        System.out.println("");
        
        testDigits.setValue(-20);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is -20");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 2");
        System.out.println("");
        
        testDigits.setValue(-2);
        
        System.out.println("The z value is: " + testDigits.getValue());
        System.out.println("expected z value is -2");
        System.out.print("the amount of digits in "+ testDigits.getValue() + ": ");
        testDigits.printDigits();
        System.out.println("expected number of digits is 1");
        System.out.println("");
        
        //TASK 4
        System.out.println("Task 4");
        System.out.println("________");
        
        //creating object that accepts one double value
        DigitalThermometer testThermo = new DigitalThermometer(12);
        
        //testing get method
        System.out.println(testThermo.getVoltage());
        System.out.println("Expected: 12.0");
        
        //testing calculateTemp() method
        //if with range, temperature should be printed
        //if outside 12.0 - 18.0, a error message should be printed
        
        
        testThermo.calculateTemp();
        System.out.println("expected temp: 25.0");
        System.out.println("");
        
        //testing set method 
        testThermo.setVoltage(14);
        
        System.out.println(testThermo.getVoltage());
        System.out.println("Expected: 14.0");
        //making sure that values that fall within range with print temp correctly 
        
        testThermo.calculateTemp();
        System.out.println("expected temp: 150.0");
        System.out.println("");
        
        //testing set method 
        testThermo.setVoltage(18);
        
        System.out.println(testThermo.getVoltage());
        System.out.println("Expected: 18.0");
        //making sure that values that fall within range with print temp correctly 
        
        testThermo.calculateTemp();
        System.out.println("expected temp: 1150.0");
        System.out.println("");
        
        //testing set method 
        testThermo.setVoltage(11);
        
        System.out.println(testThermo.getVoltage());
        System.out.println("Expected: 11.0");
        
        //testing to see if too low error works 
        System.out.print("temperature is: ");
        testThermo.calculateTemp();
        System.out.println("expected temp: ERROR: Vm TOO LOW");
        System.out.println("");
        
        testThermo.setVoltage(19);
        
        System.out.println(testThermo.getVoltage());
        System.out.println("Expected: 19.0");
        //testing to see if too high error works
        System.out.print("temperature is: ");
        testThermo.calculateTemp();
        System.out.println("expected temp: ERROR: Vm TOO HIGH");
        System.out.println("");
    }
    
}
