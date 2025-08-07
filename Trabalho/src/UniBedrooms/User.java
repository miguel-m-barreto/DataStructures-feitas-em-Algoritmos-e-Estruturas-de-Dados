package UniBedrooms;

import java.io.Serializable;

public interface User extends Serializable {
    /**
     * returns the user login
     * @return login String
     */
    String getLogin();

    /**
     * returns the user name
     * @return name String
     */
    String getName();

    /**
     * returns the user university
     * @return university String
     */
    String getUniversity();

}
