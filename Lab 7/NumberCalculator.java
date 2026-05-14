//Ian McGaha
//SLY991
public class NumberCalculator
{
    //instance variables for 2 ints
    private int x;
    private int y;
    
    //constructor for numbercalculator
    public NumberCalculator (int x, int y){
        this.x = x;
        this.y = y;
    }
    //get sum
    public int getSum(){
        return x+y;
    }
    //get difference
    public int getDifference(){
        return x-y;
    }
    //get product
    public int getProduct(){
        return x*y;
    }
    //get average
    public double getAverage(){
        return (double) (x+y)/2;
    }
    //get distance
    public int getDistance(){
        return Math.abs(x-y);
    }
    //get maximum
    public int getMaximum(){
        return Math.max(x,y);
    }
    //get minimum
    public int getMinimum(){
        return Math.min(x,y);
    }
}
