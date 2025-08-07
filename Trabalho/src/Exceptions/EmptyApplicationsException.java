package Exceptions;

public class EmptyApplicationsException extends RuntimeException {

    private static final String EMPTY_APPLICATIONS = "Inexistencia de candidaturas.";

    public EmptyApplicationsException() {
        super(EMPTY_APPLICATIONS);

    }


}
