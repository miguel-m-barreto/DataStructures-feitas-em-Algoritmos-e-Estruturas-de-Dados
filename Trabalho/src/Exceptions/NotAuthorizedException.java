package Exceptions;

public class NotAuthorizedException extends RuntimeException{
    private static final String NOT_AUTHORIZED = "Operacao nao autorizada.";

    public NotAuthorizedException(){
        super(NOT_AUTHORIZED);
    }
}
