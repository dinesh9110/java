import java.util.Scanner;
public class driver {
    public static void main(String[] args) {
        
    
    Scanner s=new Scanner(System.in);
    System.out.println("1. minicab : \n 2. luxury cab:");
    int ch=s.nextInt();
    switch(ch){
        case 1 :
            System.out.println("enter pickup location:");
            String Pickup_loc=s.next();
            System.out.println("enter the destination:");
            String destination=s.next();
            uber u=new minicab(Pickup_loc, destination, 250);
            minicab m=(minicab)u;
            System.out.println("pickup location:"+m.Pickup_loc);
            System.out.println("destination:"+m.destination);
            System.out.println("price:"+m.price);
        case 2:
            System.out.println("enter pickup location:");
            String Pickup_loc1=s.next();
            System.out.println("enter the destination:");
            String destination1=s.next();
            uber u1=new luxcab(Pickup_loc1, destination1, 500);
            luxcab l=(luxcab)u1;
            System.out.println("pickup location:"+l.Pickup_loc);
            System.out.println("destination:"+l.destination);
            System.out.println("price:"+l.price);
            


 
    }
    
}

    
}
