package UniBedrooms;

import dataStructures.Iterator;

import java.io.Serializable;

public interface Room extends Serializable {
    /**
     * returns the name of the student
     *
     * @return name String
     */
    String getName();

    /**
     * return the room code
     *
     * @return code String
     */
    String getCode();

    /**
     * returns the login of the manager of the room
     *
     * @return manLogin String
     */
    String getManLogin();

    /**
     * returns the university that the room is a part of
     *
     * @return university String
     */
    String getUniversity();

    /**
     * returns the city where the room is located
     *
     * @return city String
     */
    String getCity();

    /**
     * returns the floor number of the room
     *
     * @return floor int
     */
    int getFloor();

    /**
     * returns the description of the room
     *
     * @return desc String
     */
    String getDesc();

    /**
     * returns true if the room is occupied, false if it isn't
     *
     * @return occupied boolean
     */
    boolean isOccupied();

    /**
     * changes the state of the room to the value of state, given as a parameter
     *
     * @param state String
     */
    void setState(String state);

    /**
     * return true if this is before other in the sorting order given by the teachers
     *
     * @param other Room
     * @return isBefore boolean
     */
    boolean isBefore(Room other);

    /**
     * adds a new application to the room
     *
     * @param application Application
     */
    void addApplication(Application application);

    /**
     * accepts an application of a student to this room
     *
     * @param stdLogin String
     */
    void acceptApplication(String stdLogin);

    /**
     * lists all the applications to this room
     *
     * @return listApplications Iterator<Applications>
     */
    Iterator<Application> listApplications();

    /**
     * returns true if there are no applications to this room, false otherwise
     *
     * @return applications.isEmpty() boolean
     */
    boolean applicationsEmpty();

    /**
     * returns true if the room has an application from a student with stdLogin, false otherwise
     *
     * @param stdLogin String
     * @return hasApplication boolean
     */
    boolean hasApplication(String stdLogin);

    /**
     * removes an application from student with stdLogin if it exists
     *
     * @param stdLogin String
     */
    void removeApplicationFromStudent(String stdLogin);

    /**
     * removes all the applications other students have to this room
     */
    void removeStudentApplications();
}
