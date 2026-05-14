//Ian McGaha
//SLY991

public class Employee
{
// the four instance variables
private String name;
private String jobTitle;
private double salary;
private int sickDays;

//Constructor for employee that takes 4 arguements
public Employee(String name, String jobTitle, double salary, int sickDays){
    //initializing variables
    this.name = name;
    this.jobTitle = jobTitle;
    this.salary = salary;
    this.sickDays = sickDays;
    
}
//creating methods to get the variable values
public String getName(){        //get employee name
    return name;
}

public String getJobTitle(){   //get job title
    return jobTitle;
}

public double getSalary(){     //get salary
    return salary;
}

public int getSickDays(){      //get number of sick days
    return sickDays;
}

//creating mutators to change variable values
public void increaseSalary(double percent){     //Increase salary
    salary = salary * (1+(percent/100));
}

public void decreaseSalary(double percent){     //Decrease salary
    salary *= (1-(percent/100));
}

public void addSickDays(){     //add sick days
    sickDays += 1; 
}

public void removeSickDays(){     //remove sick days
    sickDays -= 1; 
}

public void changeJobTitle(String newTitle){     //chane job title
    jobTitle = newTitle;

}
public void setSalary(double salary){
    this.salary = salary;
}
}
