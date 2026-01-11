import utils.User;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class UserManager {

    private static volatile UserManager userInstance;

    private final Map<String, User> users;

    private final AtomicInteger idCounter = new AtomicInteger(0);

    public UserManager() {
        this.users = new ConcurrentHashMap<>();
    }

    public static UserManager getUserInstance() {
        if (userInstance == null) {
            synchronized (UserManager.class) {
                if (userInstance == null) {
                    userInstance = new UserManager();
                }
            }
        }
        return userInstance;
    }

    public List<User> getAllUsers() {
        return users.entrySet().stream()
                .map(Map.Entry::getValue)
                .toList();
    }

    public Optional<User> findUserByUserId(String userId) {
        return users.entrySet().stream()
                .filter(u -> u.getKey().equals(userId))
                .map(Map.Entry::getValue)
                .findFirst();
    }

    public Optional<User> addUser(User user) throws IllegalAccessException {
        if (user == null) {
            throw new IllegalAccessException("User details should not be empty");
        }
        if (users.get(user.getEmail()) != null) {
            throw new IllegalAccessException("User already exists");
        }
        int newUserId = idCounter.incrementAndGet();
        user.setId(newUserId);
        user.setUserId(user.getName()+ user.getPassword());
        users.putIfAbsent(user.getUserId(), user);
        return Optional.of(user);
    }

    public String removeUserByUserId(String userId) throws IllegalAccessException {
        if (userId == null) {
            throw new IllegalAccessException("email should not be null");
        }
        if (users.remove(userId) != null) {
            return "User removed successfully";
        }
        return "User not found";
    }

    public User userLogin(String userName, String password) {
        if(users.containsKey(userName+""+password)){
            return users.get(userName+""+password);
        }
        return null;
    }
}
