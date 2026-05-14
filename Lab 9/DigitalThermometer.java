//Ian McGaha
//SLY991
public class DigitalThermometer
{
    // instance variables - stored as a double that represents Vm
    private double t;
    //creating constructor that takes a single t value
    public DigitalThermometer(double t){
        this.t = t;
    }
    //creating setter mutator to change t value
    public void setVoltage(double t){
        this.t = t;
    }
    //getter method that returns the double variable t
    public double getVoltage(){
        return t;
    }
    //creating method that will calculate temperature
    public void calculateTemp(){
        //instance variables relating to resistance, voltage, and temperature
        //resistance
        double R0 = 100.0;
        double Rs = 75.0;
        //volatage
        double Vs = 20.0;
        double Vm = t;
        double Vmin = 12.0;
        double Vmax = 18.0;
        
        double k = 0.5;
        //temperature
        double T = ((Rs/k)*(Vm/(Vs-Vm)))-(R0/k);
        if (t>Vmax){
            System.out.println("ERROR: Vm TOO HIGH");
        }
        else if (t>=Vmin){
            System.out.println("The temperature = " + T);
        }
        else if (t<Vmin){
            System.out.println("ERROR: Vm TOO LOW");
        }
    }
    
}
