package School.ManagementSystem.exceptionHandling;

public class ValidationException extends RuntimeException{
    public ValidationException(String message){
        super(message);
    }
}
