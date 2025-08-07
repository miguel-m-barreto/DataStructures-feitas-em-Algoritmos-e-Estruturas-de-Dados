package UniBedrooms;

import dataStructures.DoubleList;
import dataStructures.Iterator;
import dataStructures.List;

public class RoomClass implements Room {
    static final long serialVersionUID = 0L;

    final String code;
    final String manLogin;
    final String name;
    final String university;
    final String city;
    final String desc;
    final int floor;
    boolean occupied;
    List<Application> applications;


    public RoomClass(String code, String manLogin, String name, String university, String city, int floor, String desc) {
        this.code = code;
        this.manLogin = manLogin;
        this.name = name;
        this.university = university;
        this.city = city;
        this.desc = desc;
        this.floor = floor;
        this.applications = new DoubleList<>();
        this.occupied = false;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public String getManLogin() {
        return manLogin;
    }

    public String getUniversity() {
        return university;
    }

    public String getCity() {
        return city;
    }

    public int getFloor() {
        return floor;
    }

    public String getDesc() {
        return desc;
    }

    public boolean isOccupied() {
        return occupied;
    }

    //Pre: applications.isEmpty()
    public void setState(String state) {
        occupied = state.equalsIgnoreCase("ocupado");
    }

    public boolean isBefore(Room other) {
        int compareCities = this.city.compareTo(other.getCity());
        if (compareCities < 0) return true;
        else if (compareCities == 0) {
            return this.code.compareTo(other.getCode()) < 0;
        } else return false;
    }

    public void addApplication(Application apply) {
        applications.addLast(apply);
    }

    public void acceptApplication(String stdLogin) {
        occupied = true;
        applications = new DoubleList<>();
    }

    public Iterator<Application> listApplications() {
        return applications.iterator();
    }

    public boolean applicationsEmpty() {
        return applications.isEmpty();
    }

    public boolean hasApplication(String stdLogin) {//se true n tem app
        for (int i = 0; i < applications.size(); i++) {
            if (applications.get(i).getStd().getLogin().equalsIgnoreCase(stdLogin)) return true;
        }
        return false;
    }

    public void removeStudentApplications() {
        for (int i = 0; i < applications.size(); i++) {
            applications.get(i).getStd().removeRoomApplication(this.code);
        }
    }

    public void removeApplicationFromStudent(String stdLogin) {
        for (int i = 0; i < applications.size(); i++) {
            if (applications.get(i).getStd().getLogin().equalsIgnoreCase(stdLogin)) applications.remove(i);
        }
    }
}
