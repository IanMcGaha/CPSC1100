//Ian McGaha
//SLY991
public class CarSimulator
{
    //amount of gas left in tank
    private double gas;
    //miles per gallon of car
    private double mpg;
    //cost of gas per gallon
    private double $gas;
    
    //get method for the cost of driving 100 miles
    public double getCostPer100Miles(){
        return (100/mpg) * $gas;
    }
    //get method for distance left
    public double getDistance(){
        return mpg * gas;
    }
    //constructor for car object
    public CarSimulator(double gas, double mpg, double $gas){
        this.gas = gas;
        this.mpg = mpg;
        this.$gas = $gas;
    }
}
