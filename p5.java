//write a program to check whether the number is palindrome or not
import java.util.Scanner;
public class p5{
    public static void main(String []args){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        int r=0;
        int t=n;
        while (t!=0){
         r=(r*10)+(t%10);
         t/=10;
        }
        if (n==r)
        {
            System.out.println("it is a palindrome");
        }
        else{
            System.out.println("it is not a palindrome");
        }


        
    }
}