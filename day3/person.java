import java.util.*;
public class person {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        login a=new login();
        System.out.println("enter the username :");
        String username=s.next();
        System.out.println("enter the password :");
        String password=s.next();
        if (username.equals(a.getUserName()) && password.equals(a.getPassword())){
            System.out.println("login successful!");
        }
        else{
            System.out.println("login failed");
        }

        System.out.println("username: "+a.getUserName());
        System.out.println("password: "+a.getPassword());

        System.out.println("enter  username to be updated :");
        String newUsername=s.next();
        System.out.println("enter password to be updated :");
        String newPassword=s.next();
        a.setUserName(newUsername);
        a.setPassword(newPassword);
        System.out.println("updated username: "+a.getUserName());
        System.out.println("updated password: "+a.getPassword());
    }
    
}




