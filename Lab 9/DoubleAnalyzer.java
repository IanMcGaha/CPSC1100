//Ian McGaha
//SLY991
public class DoubleAnalyzer
{
    //double variable
    private double y;
    //creating constructor that takes a single y value
    public DoubleAnalyzer(double y){
        this.y = y;
    }
    //creating setter mutator to change y value
    public void setValue(double y){
        this.y = y;
    }
    //getter method that returns the double variable y
    public double getValue(){
        return y;
    }

    //method to analyze the double variable y
    //if positive, print positive
    //if negative, print negative
    //if zero, print zero
    //if absolute value is less than 1, print small
    //if absolute value is greater than 1,000,000, print large
    
    public void analyzeValue(){
        if (y>0){
            System.out.print("postive");
        }
        else if(y==0){
            System.out.print("zero");
        }
        else if(y<0){
            System.out.print("negative");
        }
        
        if (Math.abs(y)<1){
            System.out.println(" and small");
        }
        else if(Math.abs(y)>1000000){
            System.out.println(" and large");
        }
        
    }

}
