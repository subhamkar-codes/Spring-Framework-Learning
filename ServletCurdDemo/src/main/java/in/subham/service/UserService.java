package in.subham.service;

import in.subham.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private Map<Integer, User> userDB;

    public UserService() {
        userDB = new HashMap<>();
    }

    public User createUser(User userReq) {
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userDB.values());
    }

    public User getUserById(Integer id) {
        return userDB.get(id);
    }

    public void deleteUserById(Integer id) {
        userDB.remove(id);
    }
}