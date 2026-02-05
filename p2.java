//write a java program to count the no of digits in a program
public class p2{
    public static void main(String []args)
    {
       
        int n=8636;
        int c=0;
        while (n!=0){
            n=n/10;
            c+=1;

        }
        System.out.println("count of given digits  "+c);
    }
}