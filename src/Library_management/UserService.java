package Library_management;

import java.util.ArrayList;
import java.util.List;

public class UserService {
  private   List<User> users=new ArrayList<User>();
    public UserService(){
        users.add(new User("U1","sai","Admin@123","Admin"));
        users.add(new User("U2","kiran","Librarian@123","Librarian"));
        users.add(new User("U3","Sai Kiran","Student@123","Student"));
    }
    public User login(String userId,String password){
        for (User u: users){
            if (u.getUserId().equals(userId)&&u.getPassword().equals(password)){
                return u;
            }
        }
        return null;
    }
    public void showUsers(){
        for (User u:users){
            System.out.println("ID: " + u.getUserId() + ", Name: " + u.getName() + ", Role: " + u.getRole());
        }
    }
}
