import java.util.Scanner;
public class doctor {
     int id;
        String name;
        String specialization;
        double salary;
        static String  hospitalName="VIMS";
    public static void main(String[] args) {
        doctor d1=new doctor();
        d1.id=101;
        d1.name="dinesh";
        d1.specialization="orthopaedic";
        d1.salary=70000;
        System.out.println("id:"+d1.id);
        System.out.println("name:"+d1.name);
        System.out.println("specialization:"+d1.specialization);
        System.out.println("salary:"+d1.salary);
        System.out.println("hospital"+d1.hospitalName);
        System.err.println("==============================================");

        doctor d2=new doctor();
        d2.id=102;
        d2.name="rajeev";
        d2.specialization="cardio";
        d2.salary=90000;
        System.out.println("id:"+d2.id);
        System.out.println("name:"+d2.name);
        System.out.println("specialization:"+d2.specialization);
        System.out.println("salary:"+d2.salary);
        System.out.println("hospital:"+d2.hospitalName);
        

       
    }
    
}
