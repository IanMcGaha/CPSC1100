
/**
 * Write a description of class ValueAnalyzer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ValueAnalyzer
{
    //instance variable for int
    private int x;

    //Constructor that accepts int value
    public ValueAnalyzer(int x){
        this.x = x;
    }
    //creating setter mutator to change x value
    public void setValue(int x){
        this.x = x;
    }
    //getter method for int value
    public int getValue(){
        return x;
    }
    //method to return: 
    //1 for positive int values
    //0 if x=0
    //-1 for negative int values
    public int analyzeValue(){
        if (x>0){
            x=1;
        }
        else if(x==0){
            x=0;
        }
        else if(x<0){
            x=-1;
        }
        return x;
    }

}
