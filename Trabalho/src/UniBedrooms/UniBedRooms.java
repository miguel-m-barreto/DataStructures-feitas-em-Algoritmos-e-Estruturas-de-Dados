package UniBedrooms;

import Exceptions.*;
import dataStructures.Iterator;

import java.io.Serializable;

public interface UniBedRooms extends Serializable {
    /**
     * Adds a new student to the students list
     *
     * @param login      String
     * @param name       String
     * @param age        String
     * @param city       String
     * @param university String
     * @throws UserExistsException if a user with the same login already exists
     */
    void addStudent(String login, String name, int age, String city, String university) throws UserExistsException;

    /**
     * Adds a new manager to the managers list
     *
     * @param login      String
     * @param name       String
     * @param university String
     * @throws UserExistsException if a user with the same login already exists
     */
    void addManager(String login, String name, String university) throws UserExistsException;

    /**
     * Adds a new room to the rooms list
     *
     * @param code       String
     * @param manLogin   String
     * @param name       String
     * @param university String
     * @param city       String
     * @param floor      int
     * @param desc       String
     * @throws RoomExistsException    if there already exists a room with the same code
     * @throws ManNotFoundException   if there is no manager with manLogin in the system
     * @throws NotAuthorizedException if the manager with manLogin does not belong to the university given
     */
    void addRoom(String code, String manLogin, String name, String university, String city, int floor, String desc) throws RoomExistsException, ManNotFoundException, NotAuthorizedException;

    /**
     * returns true if a student with the login given exists in the system, false otherwise
     *
     * @param login String
     * @return getUser!=0 boolean
     */
    boolean hasStd(String login);

    /**
     * returns true if manager with the login given exists in the system, false otherwise
     *
     * @param login String
     * @return getUser!=0 boolean
     */
    boolean hasMan(String login);

    /**
     * returns true if a room with the code given exists in the system, false otherwise
     *
     * @param code String
     * @return getRoom != 0 boolean
     */
    boolean hasRoomCode(String code);

    /**
     * returns the student with the login given
     *
     * @param login String
     * @return student UserStudent
     */
    UserStudent getStudent(String login);

    /**
     * returns the manager with the login given
     *
     * @param login String
     * @return manager UserManager
     */
    UserManager getManager(String login);

    /**
     * returns the room with the code given
     *
     * @param code String
     * @return room Room
     */
    Room getRoom(String code);

    /**
     * returns an iterator for the applications to the room with the code given
     *
     * @param code     String
     * @param manLogin String
     * @return applications list iterator
     * @throws RoomNotFoundException      if there is no room with the given code in the system
     * @throws NotAuthorizedException     if manLogin does not correspond to the room managers login
     * @throws EmptyApplicationsException if the room has no applications
     */
    Iterator<Application> listRoomApplications(String code, String manLogin) throws RoomNotFoundException, NotAuthorizedException, EmptyApplicationsException;

    /**
     * changes the state of a room
     *
     * @param code      String
     * @param roomState String
     * @param login     String
     * @throws RoomNotFoundException    if there is no room with the given code in the system
     * @throws NotAuthorizedException   if the login does not correspond to the room managers login
     * @throws ApplicationOpenException if the room has open applications
     */
    void setRoomState(String code, String roomState, String login) throws RoomNotFoundException, NotAuthorizedException, ApplicationOpenException;

    /**
     * @param code     String
     * @param manLogin String
     * @throws RoomNotFoundException    if there is no room with the given code in the system
     * @throws NotAuthorizedException   if manLogin does not correspond to the room managers login
     * @throws ApplicationOpenException if the room has open applications
     */
    void removeRoom(String code, String manLogin) throws RoomNotFoundException, NotAuthorizedException, ApplicationOpenException;

    /**
     * @param stdLogin String
     * @param roomCode String
     * @throws StdNotFoundException       if there is no student with stdLogin in the system
     * @throws NotAuthorizedException     if the student already has 10 active applications
     * @throws RoomNotFoundException      if there is no room with the given code in the system
     * @throws RoomOccupiedException      if the room is occupied
     * @throws ApplicationExistsException if the application already exists in the system
     */
    void addApplication(String stdLogin, String roomCode) throws StdNotFoundException, NotAuthorizedException, RoomNotFoundException, RoomOccupiedException, ApplicationExistsException;

    /**
     * @param roomCode String
     * @param manLogin String
     * @param stdLogin String
     * @throws RoomNotFoundException        if there is no room with the given code in the system
     * @throws NotAuthorizedException       if the manLogin does not correspond to the room manager
     * @throws StdNotFoundException         if the student does not exist in the system
     * @throws ApplicationNotFoundException if the application does not exist in the room
     */
    void acceptApplication(String roomCode, String manLogin, String stdLogin) throws RoomNotFoundException, NotAuthorizedException, StdNotFoundException, ApplicationNotFoundException;
}
