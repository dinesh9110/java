public class test {
    test(){
        this();
        System.out.println("hi");
    }
    test(int a)
    {   this();
        System.out.println(a);

    }
    test(int a, double b){
        this();
        System.out.println(a+b);
    }
    test(double b, int a){
        this();
        System.out.println(a+b);
    }
    public static void main(String []args){
        test t = new test();
        
    }
}
