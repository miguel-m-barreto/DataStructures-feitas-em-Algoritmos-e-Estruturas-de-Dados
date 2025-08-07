package UniBedrooms;

public interface Room {
    String getName();

    String getCode();

    String getManLogin();

    String getUniversity();

    String getCity();

    int getFloor();

    String getDesc();

    boolean isOccupied();

    void setState(boolean state);

    boolean isBefore(Room other);
}
