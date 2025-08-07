package UniBedrooms;

public class ApplicationClass implements Application {

    static final long serialVersionUID = 0L;
    public final UserStudent std;
    public final Room room;

    public ApplicationClass(UserStudent std, Room room) {
        this.std = std;
        this.room = room;
    }

    public UserStudent getStd() {
        return std;
    }

    public Room getRoom() {
        return room;
    }
}
