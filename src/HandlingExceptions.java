// supress, exception channing, swollowed
import java.io.FileNotFoundException;
import java.io.FileReader;

public class HandlingExceptions {
    public static void main(String[] args){
        try{
            checkEligibility(-56);
        }
//        catch(IllegalArgumentException e){
        catch(InvalidAgeException e){
            //IO.println(e.fillInStackTrace());
            IO.println(e.getMessage());
            IO.println(e.getAge());
        }


/**
 * try-with-resource --> autoclose the running db Connections or files or network connections
 */
       //try(FileReader fr = new FileReader("abc.txt")){
        try{
            checkFileAvailability();
        }
        catch(FileNotFoundException e) {
            IO.println(e.getMessage());
        }
    }

    // we can use custom exception in throws also
    public static void checkEligibility(int age) throws InvalidAgeException{
        if(age <=0){
            //throw new IllegalArgumentException("Age cannot be negetive");

            /**custom exception handling  !!!!! --- IMP*/
            throw new InvalidAgeException("You are not eligible to access the benefit",age);
        }
        if(age > 3){
            IO.println("You are eligible for the health benefits");
        }
    }


    // Throws : throws give thes the type of exception that has occurred to its parent class
    //           now parent class will handle the exception by try catch block
    private static void checkFileAvailability() throws FileNotFoundException {
        FileReader fr = new FileReader("java.txt");
    }
}

// Custom exception will in explaining the name of the exception to tell why are we using that exception
// and while handling the exception one can understand why the exception has occurred


class InvalidAgeException extends Exception{
    int age;
    public InvalidAgeException(String message,int age ){ // hear the message the user want to send will be passed when this exception is called
        super(message);
        this.age= age;
    }

    public int getAge(){
        return age;
    }

}