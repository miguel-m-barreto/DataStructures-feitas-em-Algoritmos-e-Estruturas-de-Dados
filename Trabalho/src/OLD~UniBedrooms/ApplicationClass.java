package UniBedrooms;

public class ApplicationClass implements Application{
    public User student;
    public Room room;

    public ApplicationClass(User student, Room room){
        this.student = student;
        this.room = room;
    }

    public User getStudent(){
        return student;
    }

    public Room getRoom(){
        return room;
    }

}
