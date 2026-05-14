//Ian McGaha
//SLY991

public class TaxReturn
{
    
    // enum's used for task01()
public static enum FilingStatus {
SINGLE, MARRIED
}
//declare instance variables

private FilingStatus fs;
private double income;
public TaxReturn(double anIncome, FilingStatus fs) {
//initialize instance variables
income = anIncome;
this.fs = fs;
//note the parameter fs - it is a normal variable,
// and its type is "FilingStatus" - which is declared
// at the top of this class as an enum
}
//Set income method 
//I know it is not required but it will be very convient
public void setIncome(double income){
    this.income = income;
}

//Set Filing Status method 
//I know it is not required but it will be very convient
public void setFilingStatus(FilingStatus fs){
    this.fs = fs;
}

//get tax method based off: 
//Filing status (single or married)
//Tax bracket 
public double getTax(){
    if(fs == FilingStatus.SINGLE){
        if(income > 32000){//4400 + income - 32000 *.25
                income = ((8000*0.10)+((32000-8000)*0.15)+((income - 32000)*.25));
        }
        else if(income > 8000){//800 + income - 8000 *.15
                income = ((8000*0.10)+((income-8000)*0.15));
        }
        else {//income*.10
                income = (income*0.10);
            }
    }
    else {
        if(income > 64000){//8800 + income - 64000 *.25
                income = ((16000*0.10)+((64000-16000)*0.15)+((income - 64000)*.25));
        }
        else if(income > 16000){//1600 + income - 16000 *.15
                income = ((16000*0.10)+((income-16000)*0.15));
            }
        else {//income*.10
                income = (income*0.10);
        }
    }
    return income;
}
}

    

