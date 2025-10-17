public class Patient extends Person {
    private int age;
    private static int nextPatientId = 1; // same as the staff one sequence for patient id
    
    public Patient(String name, int age) {super("P" + nextPatientId, name); this.age = age;nextPatientId++;}
    public int getAge() {return age;}
    @Override
    public void displayInfo() {System.out.println("Patient [ID: "+id+", Name: "+name+", Age: "+age+ "]");}
}
