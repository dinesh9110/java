class GrandParent {
    void grand(){
        System.out.println("grand parent class");
    }

}
class parent extends GrandParent{
    void parent(){
        System.out.println("parent class ");
    }
}
class child extends parent{
    public static void main(String[] args) {
        child c= new child();
        c.grand();
        c.parent();
    }
}
