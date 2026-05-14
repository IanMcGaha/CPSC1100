//Ian McGaha
//SLY991

public class Student
{
    //Instance variables
    private String name;            //Student name
    private double totQuiz;    //Quiz score total
    private int numQuiz;     //Number of quizzes student takes
    
    //Student constructor that initializes student name
   public Student(String stuName){
       name = stuName ; 
       totQuiz = 0 ;
       numQuiz = 0 ;
       
   }
   //get methods
   //get student name
   public String getName(){
       
       return name;
       
   }
   //get number of quizes
   public int getNumQuiz(){
       
       return numQuiz;
       
   }
   //get total score of quizzes
   public double getTotQuiz(){
       return totQuiz;
   }
   //get average score
   public double getAvgScore(){
       return totQuiz/numQuiz;
   }
   //mutator to add quiz score and quiz number
   public void addQuiz(double score){
       totQuiz += score;
       numQuiz += 1;
   }
   
}
