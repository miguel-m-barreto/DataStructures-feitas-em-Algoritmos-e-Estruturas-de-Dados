package UniBedrooms;

public abstract class UserAbstract implements User {
    static final long serialVersionUID = 0L;

    final String login;
    final String name;
    final String university;
    String city;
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
