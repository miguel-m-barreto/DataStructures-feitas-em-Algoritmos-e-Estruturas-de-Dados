package UniBedrooms;

public abstract class UserAbstract implements User {
    String login, name, university, type, city;
    int age;

    public UserAbstract(String login, String name, String university) {
        this.login = login;
        this.name = name;
        this.university = university;
    }

    public String getLogin() {
        return login;
    }

    public String getName() {
        return name;
    }

    public String getUniversity() {
        return university;
    }

    public int getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }
}
