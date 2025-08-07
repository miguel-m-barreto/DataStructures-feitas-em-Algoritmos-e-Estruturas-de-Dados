package UniBedrooms;

public class Student extends UserAbstract {
    int age;
    String city;

    public Student(String login, String name, int age, String city, String university) {
        super(login, name, university);
        this.age = age;
        this.city = city;
    }

    public int getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }
}
