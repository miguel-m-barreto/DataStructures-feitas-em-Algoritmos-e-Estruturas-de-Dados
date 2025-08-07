package UniBedrooms;

import Exceptions.ApplicationsOpenException;
import Exceptions.NotAuthorizedException;
import Exceptions.RoomNotFoundException;
import dataStructures.*;

public interface App {
    void addStudent(String login, String name, int age, String city, String university);

    void addManager(String login, String name, String university);

    void addRoom(String code, String manLogin, String name, String university, String city, int floor, String desc);

    boolean hasStd(String login);

    boolean hasMan(String login);

    boolean hasRoomCode(String code);

    User getStudent(String login);

    User getManager(String login);

    Room getRoom(String code);

    Iterator<User> studentIterator();

    Iterator<User> managerIterator();

    void setRoomState(String code, String roomState, String login);

    void removeRoom(String code, String manLogin) throws RoomNotFoundException, NotAuthorizedException, ApplicationsOpenException;
}
