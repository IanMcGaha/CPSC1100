import java.util.Scanner;

//Ian McGaha
//SLY991

public class Fibonacci
{
    // instance variables
    private int n;   //nth number
    private long fold1 = 1; //initial value
    private long fold2 = 1; //initial value
    private long fnew = fold1 + fold2;//equals 2
    public Fibonacci(int n){ //creating a constructor that will take an nth number 
        this.n = n;
    }

    public long getFiboNumber(){//method to retrieve fibonnaci number at nth spot
        if(n==1){//if nth term is 1 then should be equal to fold 1
            fnew = fold1;
        }
        else if(n==2){//if nth term is 2 then should be equal to fold 2
            fnew = fold2;
        }
        else if(n==3){////if nth term is 3 then should be equal to inital fnew value
            fnew = fnew;
        }
        else{//if nth term is greater than 3, the loop should start
            for(int i=0;i<=n-3;i++){//subtract 3 from n (1,2,3 covered by previous statements
                fnew = fold1 + fold2;
                fold1 = fold2;//fold 1 is now fold 2 after loop
                fold2 = fnew;//fold 2 is now the sum of fold 1 and 2
            }
        }
        return fnew;//fnew is our term at the nth input
    }

    
}
