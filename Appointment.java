public class Appointment {
    private static int nextAppointmentId = 1;
    private int appointmentId;
    private Doctor doctor;
    private Patient patient;
    private String dateTime;
    
    public Appointment(Doctor doctor, Patient patient, String dateTime) {this.appointmentId = nextAppointmentId; nextAppointmentId++;this.doctor = doctor; this.patient = patient; this.dateTime = dateTime;}

    
    public int getAppointmentId() {return appointmentId;}
    
    public Doctor getDoctor() {return doctor;}
    
    public Patient getPatient() {return patient;}
    
    public String getDateTime() {return dateTime;}
    
    public String getInfo() {return "Appointment #"+appointmentId+": Patient "+patient.getName()+" with Dr. "+doctor.getName()+" on " +dateTime;}
}
