package UniBedrooms;

import Exceptions.*;
import dataStructures.*;

public class AppClass implements App {
    public List<User> students, managers;//it is divided, first half Managers, second half Students
    public List<Room> rooms;
    private final String OCCUPIED = "OCUPADO";

    public AppClass() {
        students = new DoubleList<>();
        managers = new DoubleList<>();
        rooms = new DoubleList<>();
    }

    public void addStudent(String login, String name, int age, String city, String university) {
        sortUser(students, new Student(login, name, age, city, university));
    }

    public void addManager(String login, String name, String university) {
        sortUser(managers, new Manager(login, name, university));
    }

    public void addRoom(String code, String manLogin, String name, String university, String city, int floor, String desc) throws RoomExistsException, ManNotFoundException, NotAuthorizedException {
        if (hasRoomCode(code)) throw new RoomExistsException();
        if (!hasMan(manLogin)) throw new ManNotFoundException();
        if (!getManager(manLogin).getUniversity().equals(university)) throw new NotAuthorizedException();

        sortRoom(rooms, new RoomClass(code, manLogin, name, university, city, floor, desc));
    }

    public Iterator<User> studentIterator() {
        return students.iterator();
    }

    public Iterator<User> managerIterator() {
        return managers.iterator();
    }

    public User getStudent(String login) {//se null, nao existe
        return getUser(login, students);
    }

    public User getManager(String login) {//se null, nao existe
        return getUser(login, managers);
    }

    public boolean hasStd(String login) {
        return getUser(login, students) != null;
    }

    public boolean hasMan(String login) {
        return getUser(login, managers) != null;
    }

    public boolean hasRoomCode(String code) {
        return (getRoom(code) != null);
    }

    public User getUser(String login, List<User> list) {//se null, nao existe
        Iterator<User> tempIt = list.iterator();
        if (list.isEmpty())
            return null;
        else if (login.equalsIgnoreCase(list.getFirst().getLogin()))//se igual ao primeiro, return primeiro da lista
            return list.getFirst();
        else if (login.equalsIgnoreCase(list.getLast().getLogin()))//se igual ao ultimo, return ultimo da lista
            return list.getLast();
        else if (login.toUpperCase().compareTo("M") <= 0) {//para divir o alfabeto ao meio reduzindo o tempo de procura em mais ou menos metade(?)
            tempIt.rewind();
            while (tempIt.hasNext()) {
                if (tempIt.next().getLogin().equalsIgnoreCase(login)) {
                    tempIt.previous();
                    return tempIt.next();
                }
            }
        } else {
            tempIt.fullForward();
            while (tempIt.hasPrevious()) {
                if (tempIt.previous().getLogin().equalsIgnoreCase(login)) {
                    tempIt.next();
                    return tempIt.previous();
                }
            }
        }
        return null;
    }

    protected int findIndexLogin(List<User> list, String login) {
        Iterator<User> tempIt = list.iterator();
        if (login.toUpperCase().compareTo("M") <= 0) {
            tempIt.rewind();
            int i = 0;
            while (tempIt.hasNext()) {
                if (tempIt.next().getLogin().toUpperCase().compareTo(login.toUpperCase()) < 0) return i;
                i++;
            }
        } else {
            tempIt.fullForward();
            int i = list.size() - 1;
            while (tempIt.hasPrevious()) {
                if (tempIt.previous().getLogin().toUpperCase().compareTo(login.toUpperCase()) > 0) return i;
                i--;
            }
        }
        return -1;
    }

    protected void sortUser(List<User> list, User user) {
        String login = user.getLogin().toUpperCase();
        if (list.isEmpty()) list.addFirst(user);
        else if (login.compareTo(list.getLast().getLogin().toUpperCase()) >= 0)
            list.addLast(user);
        else if (login.compareTo(list.getFirst().getLogin().toUpperCase()) <= 0)
            list.addFirst(user);
        else
            list.add(findIndexLogin(list, login), user);
    }

    public Room getRoom(String code) {
        if (rooms.isEmpty()) return null;
        if (rooms.getFirst().getCode().equals(code))
            return rooms.getFirst();
        if (rooms.getLast().getCode().equals(code))
            return rooms.getLast();
        for (int i = 1; i < rooms.size() - 1; i++) {
            if (rooms.get(i).getCode().equals(code))
                return rooms.get(i);
        }
        return null;
    }

    protected int findIndexCode(List<Room> list, Room room) {
        if (room.getCity().toUpperCase().compareTo("M") <= 0) {
            int i = 0;
            while (!room.isBefore(list.get(i))) {
                i++;
            }
            return i;
        } else {
            int i = list.size() - 1;
            while (room.isBefore(list.get(i))) {
                i--;
            }
            return i;
        }
    }

    protected void sortRoom(List<Room> list, Room room) {
        if (list.isEmpty()) list.addFirst(room);
        else if (!room.isBefore(list.getLast()))
            list.addLast(room);
        else if (room.isBefore(list.getFirst()))
            list.addFirst(room);
        else
            list.add(findIndexCode(list, room), room);
    }

    public void setRoomState(String code, String roomState, String login) throws RoomNotFoundException, NotAuthorizedException, ApplicationsOpenException {
        if (!hasRoomCode(code)) throw new RoomNotFoundException();
        if (!getRoom(code).getManLogin().equalsIgnoreCase(login)) throw new NotAuthorizedException();

        getRoom(code).setState(roomState.equalsIgnoreCase(OCCUPIED));

    }

    public void removeRoom(String code, String manLogin) throws RoomNotFoundException, NotAuthorizedException, ApplicationsOpenException{
        if (!hasRoomCode(code)) throw new RoomNotFoundException();
        if (!getRoom(code).getManLogin().equalsIgnoreCase(manLogin)) throw new NotAuthorizedException();

        if (rooms.getFirst().getCode().equals(code)) rooms.removeFirst();
        else if (rooms.getLast().getCode().equals(code)) rooms.removeLast();
        else rooms.remove(getRoom(code));
    }
}