public class car {
    String brand;
    String colour;
    car(String brand,String colour){
        this.brand=brand;
        this.colour=colour;
    }
    public static void main(String[] args) {
        car c=new car("rollsroyce", "black");
        System.out.println("brand:"+c.brand+"\t"+"colour:"+c.colour);

        car c1=new car("chevrolet", "white");
        System.out.println("brand:"+c1.brand+"\t"+"colour:"+c1.colour);
    }
    }
    

