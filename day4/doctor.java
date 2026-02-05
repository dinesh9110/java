public class doctor extends person {
    String specialization="dentist";
    public static void main(String[] args) {
        person p=new doctor();
        doctor d=(doctor)p;
        System.out.println(d.name);
        System.out.println(d.specialization);
    }
    
}
