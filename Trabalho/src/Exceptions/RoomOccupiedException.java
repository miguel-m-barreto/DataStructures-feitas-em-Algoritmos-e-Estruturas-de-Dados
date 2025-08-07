package Exceptions;

public class RoomOccupiedException extends RuntimeException{
    private static final String ROOM_OCCUPIED = "Quarto ocupado.";

    public RoomOccupiedException(){
        super(ROOM_OCCUPIED);
    }
}
