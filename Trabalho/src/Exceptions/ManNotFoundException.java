package Exceptions;

public class ManNotFoundException extends RuntimeException {
    private static final String MANAGER_NOT_EXISTS = "Inexistencia do gerente referido.";

    public ManNotFoundException() {
        super(MANAGER_NOT_EXISTS);
    }
}
