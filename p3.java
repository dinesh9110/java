// write a java program to get the sum of given digit number
import java.util.Scanner;
public class p3{
    public static void main(String [] args)
    {   
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        int s=0;
        while (n!=0)
        {
             s=s+(n%10);
             n=n/10;
            
        }
        System.out.println("sum of digits:"+s);
    }
}