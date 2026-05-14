//Ian McGaha
//SLY991
public class DigitPrinter
{
    //single int variable
    private int z;
    
    //Constructor that accepts int value
    public DigitPrinter(int z){
        this.z = z;
    }
    //creating setter mutator to change z value
    public void setValue(int z){
        this.z = z;
    }
    //getter method for int value
    public int getValue(){
        return z;
    }
    
    //method to test how many digits a number has
    //1 digit if less than 10
        //2 digits if greater than or equal 10
        //3 digits if greater than or equal 100
        //4 digits if greater than or equal 1000
        //5 digits if greater than or equal 10000
        //6 digits if greater than or equal 100000
        //7 digits if greater than or equal 1000000
    public void printDigits(){
        if (Math.abs(z)<10){
            System.out.println("1 digit"); 
        }
        else if (Math.abs(z)>=1000000){
            System.out.println("7 digits");
        }
        else if (Math.abs(z)>=100000){
            System.out.println("6 digits");
        }
        else if (Math.abs(z)>=10000){
            System.out.println("5 digits");
        }
        else if (Math.abs(z)>=1000){
            System.out.println("4 digits");
        }
        else if (Math.abs(z)>=100){
            System.out.println("3 digits");
        }
        else if (Math.abs(z)>=10){
            System.out.println("2 digits");
        }
        
    }
}
