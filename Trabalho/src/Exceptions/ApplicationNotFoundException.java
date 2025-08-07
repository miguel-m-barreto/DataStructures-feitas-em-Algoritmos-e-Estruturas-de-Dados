package Exceptions;

public class ApplicationNotFoundException extends RuntimeException{
    private static final String APPLICATION_NOT_EXISTS = "Inexistencia da candidatura referida.";

    public ApplicationNotFoundException(){
        super(APPLICATION_NOT_EXISTS);
    }
}
