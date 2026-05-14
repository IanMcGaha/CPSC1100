//Ian McGaha
//SLY991
import java.awt.Rectangle;
public class lab002
{
    public static void main(String[]args){//entry point
        System.out.println("House Calculations begin now:");
        //Code for my house begins now
        //House Height,Width,Depth variables defined (in feet)
        double househeight = 25.5;    //Height of house
        double housewidth = 65.2;     //Width of house
        double housedepth = 75.75;    //Depth of house
        
        //Labels for house measurements
        System.out.println("House height - " + househeight + "ft");    //House height label
        System.out.println("House width  - " + housewidth + "ft");     //House width label
        System.out.println("House depth - " + housedepth + "ft");      //House depth label

        //Window dimensions are defined (height, width, and number of windows)
        //In feet (ALL MEASUREMENTS ARE IN FEET; except for number of windows)
        double windowheight = 1.2;    //Height of windows
        double windowwidth = .75;     //Width of windows
        int windownumber = 19;        //Number of windows

        //Door dimensions are defined (height, width, and number of doors)
        //In feet (ALL MEASUREMENTS ARE IN FEET; except for number of doors)
        double doorheight = 1.75;   //Height of doors
        double doorwidth = .95;     //Width of doors
        int doornumber = 5;         //Number of doors

        //Labels for window measurements
        System.out.println("");
        System.out.println("Window Calculations:");
        System.out.println("--------------------");
        System.out.println("number of windows - " + windownumber);        //Number of windows label
        System.out.println("height - " + windowheight + "ft");            //Height of windows label
        System.out.println("width  - " + windowwidth + "ft");             //Width of winodws label

        //Labels for door measurements
        System.out.println("");
        System.out.println("Door Calculations:");
        System.out.println("--------------------");
        System.out.println("number of doors - " + doornumber);            //Number of doors label
        System.out.println("height - " + doorheight + "ft");              //Height of doors label
        System.out.println("width  - " + doorwidth + "ft");               //Width of doors label

        //surface area of the roof,floor, side wall left, side wall right, front wall, and back wall.
        double SAroof = 0;             //Surface area of roof
        double SAfloor = 0;            //Surface area of floor
        double SAsidewallleft = 0;     //Surface area of left side wall
        double SAsidewallright = 0;    //Surface area of right sidewall
        double SAfrontwall = 0;        //Surface area of front wall
        double SAbackwall = 0;         //Surface area of backwall

        //Total surface area of house considering and not considering windows and doors
        double totsa1 = 0;      //Total surface area ignoring windows and doors
        double totsa2 = 0;      //Total surface area - windows and doors

        //descriptive strings declared and initialized
        String good = "good";
        String bad = "bad";
        String boring = "boring";
        String exciting = "exciting";
        String big = "big";
        String small = "small";
        String name = "Ian";
        
        //Surface area calculations (ft squared) 
        SAroof = housewidth * housedepth;               //Surface area of roof
        SAfloor = housewidth * housedepth;              //Surface area of floor
        SAsidewallleft = housedepth * househeight;      //surface area of left side wall
        SAsidewallright = SAsidewallleft;               //surface area of right side wall
        SAfrontwall = housewidth * househeight;         //surface area of front wall
        SAbackwall = SAfrontwall;                       //surface area of back wall
        
        //Surface area labels
        System.out.println("");
        System.out.println("Surface area calculations (in ft squared): ");               
        System.out.println("--------------------------");
        System.out.println("The roof and floor will each have a surface area of - " + SAroof);              //Surface area of roof/floor label
        System.out.println("The sidewalls will each have a surface area of - " + SAsidewallleft);           //Surface area of side walls label
        System.out.println("The front and back walls will each have a surface area of - " + SAfrontwall);   //Surface area of front/back walls label
        
        //Total surface area ignoring windows
        totsa1 = SAroof + SAfloor + SAsidewallleft + SAsidewallright + SAfrontwall +SAbackwall;
        
        //Print for statement of who owns the house and total surface area ignoring windows and doors
        System.out.println("");
        System.out.println("This is " + name + "'s house. It is " + exciting + ".");                        //Printed statement of who owns the house
        System.out.println("The total surface area ignoring windows and doors = " + totsa1 + "ft^2");       //Printed statement of total surface area ignoring windows and doors          
        
        //defining Surface area of window and doors as variables
        double SAwindow = windownumber * windowheight * windowwidth;  //area of windows defined
        double SAdoors = doornumber * doorheight * doorwidth;         //area of doors defined
        
        //defining total surface area 2 by subtracting window area from total surface area 1
        totsa2 = totsa1 - SAwindow;
        
        //printing out label for total surface area - window area
        System.out.println("");
        System.out.println("Total surface area - window area = " + totsa2 + "ft^2");
        
        //defining a variable to represent Total surface area - window area - door area
        double totsa3 = totsa2 - SAdoors;
        
        //printing label for total surface area - window area - door area with 2 strings
        System.out.println("");
        System.out.println("This is " + name + "'s house. It is " + small + ".");                   //printed statement of who owns house with 2 strings
        System.out.println("The total surface area - window area - door area = " + totsa3 + "ft^2");         //printed statement of total surface area - window area - door area     
        System.out.println("");
        
        //Creating a rectangle
        Rectangle House = new Rectangle(7,13,5,10);
        
        System.out.println("Rectangle x location: " + House.getX());     //printing the x location of the rectangle
        System.out.println("Rectangle y location: " + House.getY());     //printing the y location of the rectangle
        System.out.println("Rectangle width: " + House.getWidth());      //printing the rectangle width
        System.out.println("Rectangle height: " + House.getHeight());    //printing the rectangle height
        
        //using grow method to increase rectangle size (width by 4, height by 8)
        House.grow(2,4);
        System.out.println("");
        System.out.println("After growing the rectangle: ");   //Letting readers know I grew the rectangle
        
        System.out.println("Rectangle x location: " + House.getX());     //printing the x location of the rectangle
        System.out.println("Rectangle y location: " + House.getY());     //printing the y location of the rectangle
        System.out.println("Rectangle width: " + House.getWidth());      //printing the rectangle width
        System.out.println("Rectangle height: " + House.getHeight());    //printing the rectangle height
        
        //Using Translate method to place the rectangle back to its original position
        House.translate(2,4);
        System.out.println("");
        System.out.println("Rectangle location after Translate: ");   //Letting readers know I used the Translate method
        
        System.out.println("Rectangle x location: " + House.getX());     //printing the x location of the rectangle
        System.out.println("Rectangle y location: " + House.getY());     //printing the y location of the rectangle
        System.out.println("Rectangle width: " + House.getWidth());      //printing the rectangle width
        System.out.println("Rectangle height: " + House.getHeight());    //printing the rectangle height
    } 
}
