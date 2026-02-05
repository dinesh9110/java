//wajp to find max element in an array
import java.util.Scanner;
public class array2 {
    public static void main(String[] args) {
        
       Scanner s= new Scanner(System.in);
         System.out.println("enter the size:");
         int size=s.nextInt();

        int a[]= new int[size];
        System.out.println("enter the array elements:");
        for (int i=0;i<a.length;i++){
            a[i]=s.nextInt();

        }
        int max=a[0];
        // for(int i=0;i<a.length;i++){
        //     if (max<a[i]){
        //         max=a[i];
        //     }
        // }
        // System.out.println("max of the array is  :"+max);
         int min=a[0];
        for(int i=0;i<a.length;i++){
            if (min>a[i]){
                min=a[i];
            }
        }
        System.out.println("min of the array is  :"+min);
        int l=0,r=a.length-1;
        while(l<r)
        {
            if (a[l]>max&&a[l]>a[r])
                max=a[l];
            else if (a[r]>max && a[r]>a[l])
                max=a[r];
            r--;
            l++;
        }
        System.out.println("max="+max);
         
         
    }

}
