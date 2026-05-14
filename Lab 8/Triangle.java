//Ian McGaha
//SLY991
/**
 * Write a description of class Triangle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Triangle
{
    //6 instance variables to represent the x,y locations 
    //of the three corners for the triangle
    private double x1;
    private double x2;
    private double x3;
    private double y1;
    private double y2;
    private double y3;

    //constructor that will create our triangle taking 6 variables to make 3 corners
    public Triangle(double x1,double y1,double x2,double y2,double x3,double y3){
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.x3 = x3;
        this.y3 = y3;

    }
    //get method for side length 1
    //sqrt((x2-x1)^2 + (y2-y1)^2)
    public double getSideLength1(){
        return Math.sqrt((Math.pow((x2-x1),2)+(Math.pow((y2-y1),2))));
    }
    //get method for side length 2
    //sqrt((x3-x1)^2 + (y3-y1)^2)
    public double getSideLength2(){
        return Math.sqrt((Math.pow((x3-x1),2)+(Math.pow((y3-y1),2))));
    }
    //get method for side length 3
    //sqrt((x3-x2)^2 + (y3-y2)^2)
    public double getSideLength3(){
        return Math.sqrt((Math.pow((x3-x2),2)+(Math.pow((y3-y2),2))));
    }
    //get method for angle 1
    //CosA = b^2 + c^2 - a^2 / 2bc
    public double getAngle1(){
        double sideLength1 = Math.sqrt((Math.pow((x2-x1),2)+(Math.pow((y2-y1),2))));
        double sideLength2 = Math.sqrt((Math.pow((x3-x1),2)+(Math.pow((y3-y1),2))));
        double sideLength3 = Math.sqrt((Math.pow((x3-x2),2)+(Math.pow((y3-y2),2))));
        double cosA = ((((sideLength1 * sideLength1) + (sideLength2 * sideLength2)) - (sideLength3 * sideLength3))/(2* sideLength1 * sideLength2));
        double angle1 = Math.toDegrees(Math.acos(cosA));
        return angle1;
    }
    //get method for angle 2
    //CosB = c^2 + a^2 - b^2 / 2ca
    public double getAngle2(){
        double sideLength1 = Math.sqrt((Math.pow((x2-x1),2)+(Math.pow((y2-y1),2))));
        double sideLength2 = Math.sqrt((Math.pow((x3-x1),2)+(Math.pow((y3-y1),2))));
        double sideLength3 = Math.sqrt((Math.pow((x3-x2),2)+(Math.pow((y3-y2),2))));
        double cosB = ((((sideLength2 * sideLength2) + (sideLength3 * sideLength3)) - (sideLength1 * sideLength1))/(2* sideLength2 * sideLength3));
        double angle2 = Math.toDegrees(Math.acos(cosB));
        return angle2;
    }
    //get method for angle 3
    //180 degrees - Angle 1 + Angle 2 = Angle 3
    public double getAngle3(){
        double sideLength1 = Math.sqrt((Math.pow((x2-x1),2)+(Math.pow((y2-y1),2))));
        double sideLength2 = Math.sqrt((Math.pow((x3-x1),2)+(Math.pow((y3-y1),2))));
        double sideLength3 = Math.sqrt((Math.pow((x3-x2),2)+(Math.pow((y3-y2),2))));
        double cosA = ((((sideLength1 * sideLength1) + (sideLength2 * sideLength2)) - (sideLength3 * sideLength3))/(2* sideLength1 * sideLength2));
        double angle1 = Math.toDegrees(Math.acos(cosA));

        double cosB = ((((sideLength2 * sideLength2) + (sideLength3 * sideLength3)) - (sideLength1 * sideLength1))/(2* sideLength2 * sideLength3));
        double angle2 = Math.toDegrees(Math.acos(cosB));

        double angle3 = 180 - (angle1 + angle2);
        return angle3;
    }
    
    //get method for perimeter
    //add all side lengths to eachother
    public double getPerimeter(){
        double sideLength1 = Math.sqrt((Math.pow((x2-x1),2)+(Math.pow((y2-y1),2))));
        double sideLength2 = Math.sqrt((Math.pow((x3-x1),2)+(Math.pow((y3-y1),2))));
        double sideLength3 = Math.sqrt((Math.pow((x3-x2),2)+(Math.pow((y3-y2),2))));
        double perimeter = sideLength1 + sideLength2 + sideLength3;
        return perimeter;
    }
    
    //get method for area
    //base * height divided by 2
    //side length 1 times sidelength2 divided by two
    
     public double getArea(){
        double sideLength1 = Math.sqrt((Math.pow((x2-x1),2)+(Math.pow((y2-y1),2))));
        double sideLength2 = Math.sqrt((Math.pow((x3-x1),2)+(Math.pow((y3-y1),2))));
        double sideLength3 = Math.sqrt((Math.pow((x3-x2),2)+(Math.pow((y3-y2),2))));
        double area = (sideLength1 * sideLength2) / 2;
        return area;
    }
}
