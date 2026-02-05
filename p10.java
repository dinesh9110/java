//write a java program to check for amstrong
import java.util.Scanner;
public class p10 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter a number");
        int n,c=0,sum=0,rem=0;
        n=s.nextInt();
        int temp=n;
        int t=n;
        while (temp!=0)
        {
           
            temp/=10;
            c++;
        }
        while(t!=0){
            rem=t%10;
            sum=sum+(int)Math.pow(rem,c);
            t/=10;

        }
        if (sum==n){
            System.out.println("it is a amstrong number");
        }
        else{
             System.out.println("it is not a amstrong number");
        }
    }
    }
