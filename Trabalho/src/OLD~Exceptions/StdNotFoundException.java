package Exceptions;

public class StdNotFoundException extends RuntimeException{
    private static final String STUDENT_NOT_EXISTS = "Inexistencia do estudante referido.";

    public StdNotFoundException(){
        super(STUDENT_NOT_EXISTS);
    }
}
