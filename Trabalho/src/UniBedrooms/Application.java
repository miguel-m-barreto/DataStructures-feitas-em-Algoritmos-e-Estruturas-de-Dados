package UniBedrooms;

import java.io.Serializable;

public interface Application extends Serializable {

    /**
     * Returns the Room of the application
     * @return room Room
     */
    Room getRoom();

    /**
     * Returns the Student that applied
     * @return std UserStudent
     */
    UserStudent getStd();

}
