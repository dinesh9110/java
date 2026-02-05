//write a java program to check whether the number is perfect number or not
//perfect number: the sum of factors of the given number except that number 
import java.util.Scanner;
public class p8{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter  a number");
        int n=sc.nextInt();
        int s=0;
        for (int i=1;i<n;i++){
            if (n%i==0){
                s+=i;
            }
        }
        if (s==n){
            System.out.println("perfect number");
        }
        else{
            System.out.println("not a perfect number");
        }

    }
}