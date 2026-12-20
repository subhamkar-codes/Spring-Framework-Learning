package in.subham;

import java.util.List;

public class UserService {

    private List<String> usernames;



    public UserService(List<String> usernames){
        this.usernames = usernames;
    }

    public List<String> getUsernames() {
        return usernames;
    }
}
