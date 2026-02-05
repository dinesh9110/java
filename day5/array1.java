//wajp to create dynamic char array
import java.util.*;

public class array1 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("enter the array size:");
        int si=s.nextInt();
        char c[]= new char[si];
        System.out.println("enter the characters to be stored");
        for(int i=0;i<c.length;i++)
        {
               c[i]=s.next();
        }
        System.out.println(" the characters are: ");
        for(int i=0;i<c.length;i++)
        {
              System.out.print(c[i]+"\t");
        }


    }
    
}
