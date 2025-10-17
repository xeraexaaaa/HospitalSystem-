public class Hospital {
    private String name;
    private Staff[] staffList;
    private Patient[] patients;
    private Appointment[] appointments;
    private int staffCount;
    private int patientCount;
    private int appointmentCount;
    
    private static final int MAX_STAFF = 50;
    private static final int MAX_PATIENTS = 100;
    private static final int MAX_APPOINTMENTS = 200;
    
    public Hospital(String name){this.name = name; 
        this.staffList = new Staff[MAX_STAFF]; this.patients = new Patient[MAX_PATIENTS]; this.appointments = new Appointment[MAX_APPOINTMENTS];
        this.staffCount = 0; this.patientCount = 0; this.appointmentCount = 0;}
    public String getName(){return name;}
    public int getStaffCount(){return staffCount;}
    public int getPatientCount(){return patientCount;}
    public int getAppointmentCount(){return appointmentCount;}

    public Staff[] getStaff() {
    Staff[] out = new Staff[staffCount];
    System.arraycopy(staffList, 0, out, 0, staffCount);
    return out;}

    public Patient[] getPatients() {
    Patient[] out = new Patient[patientCount];
    System.arraycopy(patients, 0, out, 0, patientCount);
    return out;}
    
    public Appointment[] getAppointments() {
    Appointment[] out = new Appointment[appointmentCount];
    System.arraycopy(appointments, 0, out, 0, appointmentCount);
    return out;}
    
    //add a new staff Doctor or Nurse to the hospital
    public boolean addStaff(Staff s){if(staffCount<MAX_STAFF){staffList[staffCount++] = s;return true;}return false;}
    
    //remove a staff by shift member by ID
    public boolean removeStaff(String staffId) {
        for(int i = 0; i < staffCount; i++) {
            if(staffList[i].getId().equals(staffId)) {      
                for(int j = i; j < staffCount - 1; j++) {
                    staffList[j] = staffList[j+1];}
                staffList[--staffCount] = null;
                return true;
            }}return false;}
    
    //search for a staff member by ID
    public Staff findStaff(String staffId){for(int i = 0; i < staffCount; i++){if(staffList[i].getId().equals(staffId)){return staffList[i];}} return null;}
    
    //add a new patient
    public boolean addPatient(Patient p){if(patientCount < MAX_PATIENTS){patients[patientCount++] = p;return true;}return false;}
    
    //remove a patient by ID
    public boolean removePatient(String patientId) {
        for(int i = 0; i < patientCount; i++) {
            if(patients[i].getId().equals(patientId)) {
                for(int j = i; j < patientCount - 1; j++) {
                    patients[j] = patients[j+1];}
                patients[--patientCount] = null;
                return true;}}return false;}
    
    //search for a patient by ID
    public Patient findPatient(String patientId){for(int i = 0; i < patientCount; i++){if (patients[i].getId().equals(patientId)) {return patients[i];}}return null;}
    
    //add a new appointment
    public boolean addAppointment(Appointment appt){
        if(appointmentCount >= MAX_APPOINTMENTS){return false;}
        //check if doctor or patient already has an appointment at same time
        for(int i = 0; i < appointmentCount; i++) {
            Appointment existing = appointments[i];
            if(existing.getDateTime().equals(appt.getDateTime())) {
                if(existing.getDoctor().getId().equals(appt.getDoctor().getId()) ||
                    existing.getPatient().getId().equals(appt.getPatient().getId())){return false;}}}
        //if no conflict, add the appointment
        appointments[appointmentCount++] = appt;return true;}
    
    //remove an appointment by ID
    public boolean removeAppointment(int appointmentId) {
        for(int i = 0; i < appointmentCount; i++) {
            if(appointments[i].getAppointmentId() == appointmentId) {
                for(int j = i; j < appointmentCount - 1; j++) {
                    appointments[j] = appointments[j+1];}
                appointments[--appointmentCount] = null;
                return true;}}return false;
    }
    
    //search for an appointment by ID
    public Appointment findAppointment(int appointmentId) {for(int i = 0; i < appointmentCount; i++){if(appointments[i].getAppointmentId() == appointmentId) {return appointments[i];}}return null;}
    
}
