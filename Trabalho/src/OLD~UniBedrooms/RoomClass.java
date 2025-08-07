package UniBedrooms;

import dataStructures.DoubleList;
import dataStructures.List;

public class RoomClass implements Room {
    String code, manLogin, name, university, city, desc;
    int floor;
    boolean occupied;
    List<Application> applications;

    public RoomClass (String code, String manLogin, String name, String university, String city, int floor, String desc) {
        this.code = code;
        this.manLogin = manLogin;
        this.name = name;
        this.university = university;
        this.city = city;
        this.desc = desc;
        this.floor = floor;
        this.occupied = false;
        applications = new DoubleList<Application>();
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

    public boolean isOccupied () {
        return occupied;
    }

    public void setState (boolean state) {
        occupied = state;
    }

    public boolean isBefore (Room other){
        int compareCities = this.city.compareTo(other.getCity());
        if (compareCities < 0)
            return true;
        else if (compareCities == 0){
            return this.code.compareTo(other.getCode()) < 0;
        }
        else return false;
    }

    public void addApplication(Application apply){
       if (applications.isEmpty()) applications.addFirst(apply);
       else applications.addLast(apply);
    }
}
