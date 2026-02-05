public class car {

    String brand;
    car(String brand){
        this.brand=brand;
    }
    Engine e=new Engine("2000cc");
    public static void main(String[]args)
    {
        car c=new car("rolls royce");
        System.out.println(c.brand);
        System.out.println(c.e.cc );
    }
}
