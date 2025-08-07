package Exceptions;

public class ApplicationOpenException extends RuntimeException {
    private static final String ACTIVE_APPLICATIONS = "Candidaturas activas.";

    public ApplicationOpenException(){
        super(ACTIVE_APPLICATIONS);
    }
}
