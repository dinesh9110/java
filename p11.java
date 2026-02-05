//write a java program for a strong number
public class p11{
    public static void main(String []args)
    {
        int n=145,r=0,s=0;
        int t=n;
        while (n!=0)
        {
            r=n%10;
            int fact=1;
            for (int i=1;i<=r;i++)
            {
                fact=fact*i;
            }
            s=s+fact;
            n/=10;

        }
        if (s==t){
            System.out.println("strong");
        }
        else{
            System.out.println("not strong");
            
        }
        
    }

}