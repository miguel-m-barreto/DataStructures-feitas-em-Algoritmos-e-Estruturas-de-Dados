package UniBedrooms;

import dataStructures.DoubleList;
import dataStructures.List;

public class UserStudent extends UserAbstract {
    final int age;
    final String city;

    int applicationsNum;
    List<Application> applicationList;

    public UserStudent(String login, String name, int age, String city, String university) {
        super(login, name, university);
        this.age = age;
        this.city = city;
        this.applicationsNum = 0;
        this.applicationList = new DoubleList<>();
    }

    public int getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }

    public void addApplication(Application application) {
        applicationList.addLast(application);
        applicationsNum = applicationsNum + 1;
    }

    public void removeRoomApplication(String roomCode) {
        for (int i = 0; i < applicationList.size(); i++) {
            if (applicationList.get(i).getRoom().getCode().equalsIgnoreCase(roomCode)) {
                applicationList.remove(i);
                applicationsNum = applicationsNum - 1;
            }
        }
    }

    public void removeApplicationsOtherRooms() {
        for (int i = 0; i < applicationList.size(); i++) {
            applicationList.get(i).getRoom().removeApplicationFromStudent(this.login);//aqui, algo esta mal
        }
    }

    public void resetApplicationNum() {
        applicationsNum = 0;
    }

    public int getApplicationsNum() {
        return applicationsNum;
    }
}
