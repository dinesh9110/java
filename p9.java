//writee a java program to find prime number between range
import java.util.*;

public class p9{
    public static void print(){
        System.out.println("hello");
    }
    public static void main(String []args)
    {
Scanner s=new Scanner(System.in);
System.out.println("enter a starting value:");
int start=s.nextInt();
System.out.println("enter a ending value:");
int end=s.nextInt();
for (int i=start;i<=end;i++)
{ int c=0;
    for (int j=1;j<=i;j++)
    {
        if (i%j==0)
        {
                 c++;
        }
    }
    if (c==2)
    {
        System.err.println(i);
    }
}
        
    }
}