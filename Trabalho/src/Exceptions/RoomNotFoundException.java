package Exceptions;

public class RoomNotFoundException extends RuntimeException{
    private static final String ROOM_NOT_EXISTS = "Inexistencia do quarto referido.";

    public RoomNotFoundException(){
        super(ROOM_NOT_EXISTS);
    }
}
