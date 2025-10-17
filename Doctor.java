public class Doctor extends Staff {
    private String specialization;
    
    public Doctor(String name, String specialization, String schedule){super(name, schedule);this.specialization = specialization;}
    public String getSpecialization(){return specialization;}
    @Override
    public void displayInfo() {System.out.println("Doctor [ID: "+ id+", Name: "+name+", Specialization: "+specialization+", Schedule: "+schedule+"]");}
}
