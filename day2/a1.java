//write a java program to create username and password
import java.util.*;
public class a1 {
    String username;
    String password;
    a1(String username,String password){
     this.username=username;
     this.password=password;
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter usename :");
        String username=s.next();
        System.out.println("enter password:");
        String password=s.next();
        a1 a = new a1(username,password);
        System.err.println("user details: ");
        System.err.println("username:"+a.username+"\n"+"password:"+a.password);

        
    }
}

