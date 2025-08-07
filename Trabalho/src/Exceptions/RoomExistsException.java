package Exceptions;

public class RoomExistsException extends RuntimeException{
    private static final String ROOM_EXISTS = "Quarto existente.";

    public RoomExistsException(){
        super(ROOM_EXISTS);
    }
}
