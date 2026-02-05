

public class child  extends parent{
    @Override
    void grandparentproperty(){
        System.out.println("im a grandparent");
    }
    @Override
    void parentproperty(){
        System.out.println("im a parent");
    }
    public static void main(String []args){
    child c= new child();
    c.grandparentproperty();
    c.parentproperty();
    }
    
}
