public class Nurse extends Staff {
    private String department;
    
    public Nurse(String name, String department, String schedule) {super(name, schedule); this.department = department;}
    public String getDepartment() {return department;}
    @Override
    public void displayInfo() {System.out.println("Nurse [ID: "+id+", Name: "+name+", Department: "+department+ ", Schedule: "+schedule+ "]");}
}
