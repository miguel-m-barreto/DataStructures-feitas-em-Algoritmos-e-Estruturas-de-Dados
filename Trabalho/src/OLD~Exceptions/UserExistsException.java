package Exceptions;

import UniBedrooms.User;

public class UserExistsException extends RuntimeException{
    private static final String USER_EXISTS = "Utilizador ja existente.";

    public UserExistsException(){
        super(USER_EXISTS);
    }
}
