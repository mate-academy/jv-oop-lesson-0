package mate.academy.service;

import java.util.Objects;
import mate.academy.model.User;

public class UserService {
    private static final User[] users = new User[] {
            new User("bob@i.ua", "1234"),
            new User("alice@i.ua", "1234")
    };

    public static int getNumOfElement() {
        return users.length;
    }

    public static String getUserEmail(int index) {
        return users[index].getEmail();
    }

    public static String getUserPassword(int index) {
        return users[index].getPassword();
    }

    /**
     * Find user by email. All users are stored in <code>private static final User[] users</code>
     * @param email - the input parameter
     * @return - user if his email is equal to passed email.
     * Return <code>null</code> if there is no suitable user
     */
    public User findByEmail(String email) {
        for (User u : users) {
            if (Objects.equals(u.getEmail(), email)) {
                return u;
            }
            break;
        }
        return null;
    }
}
