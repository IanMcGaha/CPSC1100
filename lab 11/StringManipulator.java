//Ian McGaha 
//SLY991
public class StringManipulator
{
    //instance variables
    private String line;
    int count;
    //constructor to take in a line
    public StringManipulator(String line){
        this.line = line;
    }
    //method to only print upper case letters
    public void printUpper(){
        int z = line.length();
        String isUp = "";
        for(int y = 0; y < z; y++){
            if(Character.isUpperCase(line.charAt(y))){
                char w = line.charAt(y);
                isUp = isUp + w + " ";
            }
        }
        System.out.println("The uppercase characters are " + isUp);
    }
    //method to print every letter other than uppercase
    public void printEveryOther(){
        int z = line.length();
        String isLower = "";
        for(int y = 0; y < z; y++){
            if(Character.isLowerCase(line.charAt(y))){
                char w = line.charAt(y);
                isLower = isLower + w + " ";
            }
        }
        System.out.println("The uppercase characters are " + isLower);
    }
    //method to change vowels to underscore
    public void vowelsToUnderscore(){
        int z = line.length();
        char[] c = line.toCharArray();
        int y=0;

        line = line.replaceAll( "[aA eE iI oO uU]", "_" );
        System.out.println( line );
    }

    public void printVowelCount(){

        //I could not figure this out
    }
    
    public void printVowelPositions(){
      //I could not figure this out
}
}