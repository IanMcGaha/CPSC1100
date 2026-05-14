//Ian McGaha    
//SLY991
public class LoopsComputer
{
    // instance integers
    private int a;
    private int b;
    private int c;
    public int computeEvenSum(){//method to add even number 2-100
        a=2;
        b=2;
        while(b<=50){//enter loop
            a=a+(2*b);
            b++;

        }
        return a;
    }

    public int computeSquareSum(){//method to add squares 1-100 
        a=1;
        b=0;
        while(a<=100){//enter loop
            b=b+(a*a);
            a++;
        }
        return b;
    }

    public void printPowers(){//method to print the powers of 2
        a=0;
        for(a=0;a<=20;a++){
            b=(int) Math.pow(2,a);
            System.out.println("2^" + a + "= "+ b);
            
        }

    }

    public int oddSum(int a, int b){// method to find the sum of all odd inputs between a and b
        this.a = a;
        this.b = b;
        c=a;
        if(a%2==0){//if there is not a remainder a is an even number

            if(b%2==0){ //if there is not a remainder b is an even number
                b=b-1;
                a= a+ 1;
                while((a+2)<=b){
                    c = c + (a+2);
                    a++;
                    a++;
                }
            }
            else{//if b is odd and 
                a+=1;
                while((a+2)<=b){
                    c = c + (a+2);
                    a++;
                    a++;
                }
            }
        }
        else{

            if(b%2==0){
                b=b-1;
                while((a+2)<=b){
                    c = c + (a+2);
                    a++;
                    a++;
                }
            }
            else{

                while((a+2)<=b){
                    c = c + (a+2);
                    a++;
                    a++;
                }
            }
        }
        return c;

    }
}
