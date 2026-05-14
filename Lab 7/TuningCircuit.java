//Ian McGaha
//SLY991
public class TuningCircuit
{
    //3 instance variables for task04 
    //frequency
    private double freq;
    private double Cmin;
    private double Cmax;
    private double C; 
    private double L; 
    
    //create constructor for tuning circuit
    public TuningCircuit(double freq, double Cmin, double Cmax){
        this.freq = freq;
        this.Cmin = Cmin;
        this.Cmax = Cmax;
    }
    //get method for Fmin
    public double getFMin(){
        //define C
        C = Math.sqrt(Cmin * Cmax);
        //define L
        L = (Math.pow((2 * Math.PI),2)/((freq * freq)*C));
        return (2 * Math.PI)/(Math.sqrt(L * Cmax));
    }
    //get method for Fmax
    public double getFMax(){
        //define C
        C = Math.sqrt(Cmin * Cmax);
        //define L
        L = (Math.pow((2 * Math.PI),2)/((freq * freq)*C));
        return (2 * Math.PI)/(Math.sqrt(L * Cmin));
    }
}
