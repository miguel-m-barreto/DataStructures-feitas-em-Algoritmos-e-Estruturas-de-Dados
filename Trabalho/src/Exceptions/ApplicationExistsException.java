package Exceptions;

public class ApplicationExistsException extends RuntimeException{
    private static final String APPLICATION_EXIST = "Candidatura existente.";

    public ApplicationExistsException(){
        super(APPLICATION_EXIST);
    }
}
