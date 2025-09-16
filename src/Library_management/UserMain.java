package Library_management;

import java.util.Scanner;

public class UserMain {
    public static void main(String[] args) {
        UserService userService=new UserService();
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter User Id:");
        String userId= scanner.nextLine();
        System.out.println("Enter Password");
        String password=scanner.nextLine();
        User u=userService.login(userId,password);
        if (u!=null) {
            System.out.println("Login Successful");
            System.out.println("Role: "+u.getRole());

            if (u.getRole().equals("Admin")) {
                System.out.println("You can manage users and books");
            } else if (u.getRole().equals("Librarian")) {
                System.out.println("You can manage books");


            } else if (u.getRole().equals("Student")) {
                System.out.println("You can borrow and return books");

            }else {
                System.out.println("\nInvalid Credentials");
            }
        }


        //userService.showUsers();
        scanner.close();
    }

}
