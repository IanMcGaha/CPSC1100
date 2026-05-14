//Ian McGaha
//SLY991

public class EmployeeTester
{
    //creating first object using Employee constructior
    public static void main(String[] args) {//entry point
        Employee employee1 = new Employee("Ian","IT Specialist",67000.00,10);
        
    //testing to see if all variables and get methods are correct
        //testing name variable and get function
    System.out.println("The employee's name is "
    + employee1.getName());
    System.out.println("Expected value = Ian ");
    System.out.println("");
    
    //testing job title variable and get function
    System.out.println("The employee's job title is "
    + employee1.getJobTitle());
   System.out.println("Expected value = IT Specialist ");
   System.out.println("");
   
   //testing salary variable and get function
    System.out.println("The employee's salary is "
    + employee1.getSalary());
    System.out.println("Expected value = 67000");
    System.out.println("");
    
    //testing sick days variable and get function
    System.out.println("The employee's number of sick days is "
    + employee1.getSickDays());
   System.out.println("Expected value = 10 ");
   System.out.println("");
   
   //testing mutators
   employee1.increaseSalary(15);   //testing increase salary mutator
   System.out.println("The employee's salary after a 15% raise is " +
   employee1.getSalary());
   System.out.println("expected = 77050.0");
   System.out.println("");
   
   employee1.setSalary(67000);     //setting salary back to original
   
   employee1.decreaseSalary(15);   //testing decrease salary mutator
   System.out.println("The employee's salary after a 15% decrease from $67,000 is "
   + employee1.getSalary());
   System.out.println("expected = 56950.0");
   System.out.println("");
   
   employee1.removeSickDays();     //testing remove sick days mutator
   System.out.println("The employee's total sick days after removing 1 is " 
   + employee1.getSickDays());
   System.out.println("expected = 9");
   System.out.println("");
   
   employee1.addSickDays();     //testing add sick days mutator
   System.out.println("The employee's total sick days after adding 1 is back to " 
   + employee1.getSickDays());
   System.out.println("expected = 10");
   System.out.println("");
   
   employee1.changeJobTitle("Senior Technician");   //testing mutator to change job title 
   System.out.println("The employee's new job title is " 
   + employee1.getJobTitle());
   System.out.println("expected = Senior Technician");
    }
}
