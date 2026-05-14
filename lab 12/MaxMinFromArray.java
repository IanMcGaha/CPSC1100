import java.util.Random;
//Ian McGaha
//SLY991
public class MaxMinFromArray
{
    // instance variables 
    private int[]Array1D; //1d array
    private int[][]Array2D;  //2d array

    public MaxMinFromArray(){
        final int x = 20;
        final int y = 10;
        final int z = 10;
        Array1D = new int[x];//creating 1d array with a range of 20 elements
        Array2D = new int[y][z];//creating a 2d array with 10 rows and columns
        Random generator = new Random();//creating random number generator
        //filling the array
        int currentSize = 0;//initial value of current size of array
        //filling array 1d
        for(currentSize = 0; currentSize<Array1D.length;currentSize++){
            Array1D[currentSize] = 1 + generator.nextInt(100);//(0 through 99) + 1 = 1 through 100
        }
        //filling array 2d
        for (currentSize = 0; currentSize < Array2D.length; currentSize++) {//2 loops for both dimensions
            for (int j = 0; j < Array2D[currentSize].length; j++) {
                Array2D[currentSize][j] = 1 + generator.nextInt(100);
            }
        }
    }
    
    public void getArray1DValue(){//Method to access the numbers of the array
        for(int i = 0; i<Array1D.length;i++){//for every element of the array print the number
            System.out.print(Array1D[i]+" ");
        }
        System.out.println("");
    }

    public void getMaxFromArray1D(){//Method to access the maximum of the array
        int largest = Array1D[0];//initially the largest number is going to be the first number
        for(int element : Array1D)//check every element of the array
        {
            if(element>largest){//if the current element is bigger than the last largest replace it
                largest = element;
            }
        }
        System.out.println("The largest number in the array is " + largest);
        System.out.println();
    }

    public void getMinFromArray1D(){//Method to access the minimum of the array
        int smallest = Array1D[0];//initially the smallest number is going to be the first number
        for(int element : Array1D)//check every element of the array
        {
            if(element<smallest){//if the current element is smaller than the last smallest replace it
                smallest = element;
            }
        }
        System.out.println("The smallest number in the array is " +smallest);
        System.out.println();
    }

    public void getArray2DValue(){//method to access the values of 2d array
        for (int[] element : Array2D)
        {
            for (int value : element) //check every value of every position based on row and column
            {
                System.out.print(value + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    
    public void getMaxFromArray2D(){//method to access the maximum of 2d array
        int largest = Array2D[0][0];//largest is initially first number
        for(int[] element : Array2D){//creating loop that loops through every column and row
            for(int value : element){
                if(value>largest){//if value is larger than largest then replace
                    largest = value;
                }
            }
        }
        System.out.println("The largest number in the array is " + largest);
        System.out.println();
    }
    
    public void getMinFromArray2D(){//method to access the minimum of 2d array
        int smallest = Array2D[0][0];//first number is initially the smallest
        for(int[] element : Array2D){
            for(int value : element){
                if(value<smallest){//if value is smaller than smallest then replace
                    smallest = value;
                }
            }
        }
        System.out.println("The smallest number in the array is " + smallest);
        System.out.println();
    }
}
