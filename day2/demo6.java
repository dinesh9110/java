 class employee {
   employee()
   {
    int x=10;
        System.out.println("empid:"+x);
    }
    
}
 class doctor{
    doctor()
    {
        String name="dinesh";
        System.err.println("name:"+name);
    }

}
 class personal
{
     personal()
    {
         int age=10;
         System.err.println("age:"+age);
    }
}
class user
{
    user()
{
    String email1="dinesh@gmail.com";
    System.err.println("email:"+email1);
}
}
class customer
{
     customer()
    {
        String phno="9101199191";
        System.err.println("phno:"+phno);
    }
}
class demo6{
    public static void main(String[] args) {
        employee e =new employee();
        doctor d = new doctor();
        personal p = new personal();
        user u=new user();
        customer c=new customer();

    }
}

