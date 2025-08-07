import Exceptions.*;
import UniBedrooms.*;
import dataStructures.Iterator;

import java.io.*;
import java.util.Scanner;

public class Main {
    //SERIALIZATION
    private static final String DATA_FILE = "data.dat";

    //USER COMMANDS
    public static final String EXIT = "XS";
    public static final String ADD_STD = "IE";
    public static final String INFO_STD = "DE";
    public static final String ADD_MAN = "IG";
    public static final String INFO_MAN = "DG";
    public static final String ADD_ROOM = "IQ";
    public static final String INFO_ROOM = "DQ";
    public static final String EDIT_ROOM = "MQ";
    public static final String REMOVE_ROOM = "RQ";
    public static final String APPLICATION = "IC";
    public static final String ACCEPT_APPLICATION = "AC";
    public static final String ROOM_APPLICATION_LIST = "LC";

    //MESSAGES TO USER
    public static final String EXIT_MSG = "Obrigado. Ate a proxima.";
    public static final String NEW_STD = "Registo de estudante executado.";
    public static final String NEW_MAN = "Registo de gerente executado.";
    public static final String NEW_ROOM = "Registo de quarto executado.";
    public static final String STATE_CHANGED = "Estado de quarto actualizado.";
    public static final String ROOM_REMOVED = "Remocao de quarto executada.";
    public static final String APPLICATION_ADDED = "Registo de candidatura executado.";
    public static final String APPLICATION_ACCEPTED = "Aceitacao de candidatura executada.";
    private static final String STUDENT_INFO = "%s %s %d\n%s\n%s\n";
    private static final String MANAGER_INFO = "%s %s\n%s\n";
    private static final String ROOM_INFO = "%s %s\n%s\n%s\n%d\n%s\n%s\n";
    private static final String APPLICATION_INFO = "%s %s %s\n";

    private static boolean unknown;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String comm = getCommand(in);

        UniBedRooms uniBedRooms = load();


        while (!comm.equals(EXIT)) {
            switch (comm) {
                case ADD_STD -> addStd(uniBedRooms, in);
                case ADD_MAN -> addMan(uniBedRooms, in);
                case INFO_STD -> getStd(uniBedRooms, in);
                case INFO_MAN -> getMan(uniBedRooms, in);
                case ADD_ROOM -> addRoom(uniBedRooms, in);
                case INFO_ROOM -> getRoom(uniBedRooms, in);
                case EDIT_ROOM -> setRoomState(uniBedRooms, in);
                case REMOVE_ROOM -> removeRoom(uniBedRooms, in);
                case APPLICATION -> addApplication(uniBedRooms, in);
                case ACCEPT_APPLICATION -> acceptApplication(uniBedRooms, in);
                case ROOM_APPLICATION_LIST -> ListRoomApplications(uniBedRooms, in);
                default -> unknown = true;
            }
            if (unknown) {
                System.out.print("");
                unknown = false;
            } else
                System.out.println();
            comm = getCommand(in);
        }
        System.out.println(EXIT_MSG);
        System.out.println();
        //nao e o xs que esta a errar
        save(uniBedRooms);
        in.close();
    }

    /**
     * Reads the user input and returns it
     *
     * @param in Scanner
     * @return String input
     */
    private static String getCommand(Scanner in) {
        String input;
        input = in.next().toUpperCase();
        return input;
    }

    /**
     * Adds a new student to the system
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches UserExistsException
     */
    private static void addStd(UniBedRooms uniBedrooms, Scanner in) {
        String login = in.next(), name = in.nextLine().trim();
        int age = in.nextInt();
        String city = in.nextLine().trim();
        String university = in.nextLine();
        try {
            uniBedrooms.addStudent(login, name, age, city, university);
            System.out.println(NEW_STD);
        } catch (UserExistsException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Adds a new manager to the system
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches UserExistsException
     */
    private static void addMan(UniBedRooms uniBedrooms, Scanner in) {
        String login = in.next(), name = in.nextLine().trim();
        String university = in.nextLine();
        try {
            uniBedrooms.addManager(login, name, university);
            System.out.println(NEW_MAN);
        } catch (UserExistsException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Shows info of the student with the given login
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches StdNotFoundException
     */
    private static void getStd(UniBedRooms uniBedrooms, Scanner in) {
        String login = in.next();
        try {
            if (!uniBedrooms.hasStd(login)) throw new StdNotFoundException();
            UserStudent std = uniBedrooms.getStudent(login);
            System.out.printf(STUDENT_INFO, std.getLogin(), std.getName(), std.getAge(), std.getCity(), std.getUniversity());
        } catch (StdNotFoundException e) {
            System.out.println(e.getMessage());
        }

    }

    /**
     * Shows info of the student with the given login
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches ManNotFoundException
     */
    private static void getMan(UniBedRooms uniBedrooms, Scanner in) {
        String login = in.next();
        try {
            if (!uniBedrooms.hasMan(login)) throw new ManNotFoundException();
            User man = uniBedrooms.getManager(login);
            System.out.printf(MANAGER_INFO, man.getLogin(), man.getName(), man.getUniversity());
        } catch (ManNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Adds a new room to the system
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches RoomExistsException, NotAuthorizedException, ManNotFoundException
     */
    private static void addRoom(UniBedRooms uniBedrooms, Scanner in) {
        String code = in.next(), manLogin = in.next();
        in.nextLine();
        String name = in.nextLine();
        String university = in.nextLine();
        String city = in.nextLine();
        int floor = in.nextInt();
        in.nextLine();
        String desc = in.nextLine().trim();
        try {
            uniBedrooms.addRoom(code, manLogin, name, university, city, floor, desc);
            System.out.println(NEW_ROOM);
        } catch (RoomExistsException | NotAuthorizedException | ManNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Shows info of the room with the given code
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches RoomNotFoundException
     */
    private static void getRoom(UniBedRooms uniBedrooms, Scanner in) throws RoomNotFoundException {
        String code = in.next();
        try {
            if (!uniBedrooms.hasRoomCode(code)) throw new RoomNotFoundException();
            Room r = uniBedrooms.getRoom(code);
            System.out.printf(ROOM_INFO, r.getCode(), r.getName(), r.getUniversity(), r.getCity(), r.getFloor(), r.getDesc(), (r.isOccupied() ? "ocupado" : "livre"));
        } catch (RoomNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Changes to state of the room with the given code to state
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches RoomNotFoundException, NotAuthorizedException, ApplicationOpenException
     */
    private static void setRoomState(UniBedRooms uniBedrooms, Scanner in) {
        String code = in.next();
        String manLogin = in.next();
        String state = in.next();
        try {
            uniBedrooms.setRoomState(code, state, manLogin);
            System.out.println(STATE_CHANGED);
        } catch (RoomNotFoundException | NotAuthorizedException | ApplicationOpenException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Removes the room with the given code from the system
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches RoomNotFoundException, NotAuthorizedException, ApplicationOpenException
     */
    private static void removeRoom(UniBedRooms uniBedrooms, Scanner in) {
        String code = in.next();
        String manLogin = in.next();
        try {
            uniBedrooms.removeRoom(code, manLogin);
            System.out.println(ROOM_REMOVED);
        } catch (RoomNotFoundException | NotAuthorizedException | ApplicationOpenException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Adds a new application to the system
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches StdNotFoundException, NotAuthorizedException, RoomNotFoundException, RoomOccupiedException, ApplicationExistsException
     */
    private static void addApplication(UniBedRooms uniBedrooms, Scanner in) {
        String stdLogin = in.next();
        String roomCode = in.next();
        try {
            uniBedrooms.addApplication(stdLogin, roomCode);
            System.out.println(APPLICATION_ADDED);
        } catch (StdNotFoundException | NotAuthorizedException | RoomNotFoundException | RoomOccupiedException |
                 ApplicationExistsException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Lists all the applications to the room with the given code and given manager
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches RoomNotFoundException, NotAuthorizedException, EmptyApplicationsException
     */
    private static void ListRoomApplications(UniBedRooms uniBedrooms, Scanner in) {
        String roomCode = in.next();
        String manLogin = in.next();

        try {
            Iterator<Application> it = uniBedrooms.listRoomApplications(roomCode, manLogin);

            while (it.hasNext()) {
                Application next = it.next();
                UserStudent std = uniBedrooms.getStudent(next.getStd().getLogin());
                System.out.printf(APPLICATION_INFO, std.getLogin(), std.getName(), std.getUniversity());
            }
        } catch (RoomNotFoundException | NotAuthorizedException | EmptyApplicationsException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Accepts an application from a student with the given login to a room with the given code and given manager login
     *
     * @param in          Scanner
     * @param uniBedrooms Object of the UniBedroomsClass
     *                    catches RoomNotFoundException, NotAuthorizedException, ApplicationNotFoundException
     */
    private static void acceptApplication(UniBedRooms uniBedrooms, Scanner in) {
        String roomCode = in.next();
        String manLogin = in.next();
        String stdLogin = in.next();
        try {
            uniBedrooms.acceptApplication(roomCode, manLogin, stdLogin);
            System.out.println(APPLICATION_ACCEPTED);
        } catch (RoomNotFoundException | NotAuthorizedException | ApplicationNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }


    /**
     * Reads the data from DATA_FILE
     *
     * @return Object of the ManagementClass
     * catches IOException, ClassNotFoundException
     */
    private static UniBedRooms load() {
        UniBedRooms unibedrooms;
        try {
            ObjectInputStream file = new ObjectInputStream(new FileInputStream(DATA_FILE));
            unibedrooms = (UniBedRooms) file.readObject();
            file.close();
            return unibedrooms;
        } catch (IOException | ClassNotFoundException e) {
            return new UniBedRoomsClass();
        }
    }

    /**
     * Saves the data to DATA_FILE
     *
     * @param unibedrooms Object of the ManagementClass
     *                    catches IOException
     */
    private static void save(UniBedRooms unibedrooms) {
        try {
            ObjectOutputStream file = new ObjectOutputStream(new FileOutputStream(DATA_FILE));
            file.writeObject(unibedrooms);
            file.flush();
            file.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}