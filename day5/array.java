//wajp to create an int array to store 5  elements and to fetch the 5 elements 
import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
         System.out.println("enter the size:");
         int size=s.nextInt();

        int a[]= new int[size];
        System.out.println("enter the array elements:");
        for (int i=0;i<a.length;i++){
            a[i]=s.nextInt();

        }
        System.out.println("the array elements are:");
        for (int i=0;i<a.length;i++){
            System.out.print(a[i]+"\t");

        }
        
        int sum=0;
        for (int i=0;i<a.length;i++){
            sum+=a[i];

        }
        System.out.println("\nthe sum of elements are:"+sum);
        
        
    }


}
