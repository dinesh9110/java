//write a java program to find factors of given number
import java.util.Scanner;
public class p6{
    public static void main(String []args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        int c=0;
        for (int i=1;i<=n;i++)
        {
            if (n%i==0){
                System.out.print(i+" ");
                c+=1;
            }
        }
        System.out.println("count= "+c);

    }
}