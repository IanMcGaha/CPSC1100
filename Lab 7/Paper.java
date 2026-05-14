
//Ian Mcgaha
//SLY991
public class Paper
{
    //instance variables for height and width
    private double paperHeight;
    private double paperWidth;
    //constant for unit conversion between inches and millimeters
    final double milPerInch = 25.4;
    //constructor for paper
    public Paper(double paperWidth, double paperHeight){
        this.paperHeight = paperHeight;
        this.paperWidth = paperWidth;
    }
    
    //get methods to access paper measurements
    //get width in mil
    public double getWidthInMillimeters(){
        return paperWidth * milPerInch;
    }
    //get Height in mil
    public double getHeightInMillimeters(){
        return paperHeight * milPerInch;
    }
    //get width in inch
    public double getWidthInInches(){
        return paperWidth;
    }
    //get Height in inch
    public double getHeightInInches(){
        return paperHeight;
    }
}
