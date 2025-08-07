package Exceptions;

public class ApplicationsOpenException extends RuntimeException{
    private static final String APPLICATIONS_OPEN = "Candidaturas activas.";

    public ApplicationsOpenException(){
        super(APPLICATIONS_OPEN);
    }
}
