/*
Bharat Valecha
2600240489-2
*/
import java.util.ArrayList;

class UserManager {
    private ArrayList<User> users = new ArrayList<>();

    public void register(String username, String password, String role) {
        users.add(new User(username, password, role));
    }

    public User authenticate(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        System.out.println("Invalid credentials");
        return null;
    }
}
