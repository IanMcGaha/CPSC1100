//Ian McGaha
//SLY991

public class StudentTester
{
    public static void main(String[] args) {
    //creating first object using Student constructior
    Student student1 = new Student("Ian") ;
    
    //testing to see if all variables and get methods are correct
    
    System.out.println("The student's name is "    //get student name
    + student1.getName());
    System.out.println("Expected value = Ian ");    
    
    System.out.println("The student's total score is "    //get total score
    + student1.getTotQuiz());
   System.out.println("Expected value = 0 ");
   
    System.out.println("The student's avg score is "    //get avg score
    + student1.getAvgScore());
    System.out.println("Expected value = Not available (can't divide by 0) ");
    
    //testing to see if mutator is working
    //test score should be added and 1 should be added to number of quizzes
    student1.addQuiz(97);    //add quiz grade of 97 and add quiz number +1
    
    System.out.println("");
    System.out.println("A test score of 97 will now be added");
    
    System.out.println("The student's total score is " +    //get student name
    student1.getTotQuiz());
   System.out.println("Expected value = 97 ");
   
   System.out.println("The student's number of quizzes is  "    //get number of quizes
   + student1.getNumQuiz());
   System.out.println("Expected value = 1 ");
   
   System.out.println("The student's avg score is "    //get avg score
   + student1.getAvgScore());
    System.out.println("Expected value = 97 ");
    
     //testing to see if mutator is working
    //test score should be added and 1 should be added to number of quizzes
    student1.addQuiz(91);    //add quiz grade of 91 and add quiz number +1
    System.out.println("");
    System.out.println("A test score of 91 will now be added");
    
    System.out.println("The student's total score is " //get total score
    + student1.getTotQuiz());
   System.out.println("Expected value = 188 ");
   
   System.out.println("The student's number of quizzes is  " //get number of quizes
   + student1.getNumQuiz());
   System.out.println("Expected value = 2 ");
   
   System.out.println("The student's avg score is "       //get avg score
   + student1.getAvgScore());
    System.out.println("Expected value = 94 ");
    
}
}
