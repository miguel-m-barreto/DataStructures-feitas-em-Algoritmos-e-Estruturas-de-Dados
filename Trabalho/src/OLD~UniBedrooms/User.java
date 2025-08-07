package UniBedrooms;

public interface User {
    //Estudante
    //Gerente
    //sao identificados por um login
    //gerentes e estudantes têm logins diferentes
    String getLogin();

    String getName();

    String getUniversity();

    int getAge();

    String getCity();
}
