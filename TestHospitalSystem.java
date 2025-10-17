public class TestHospitalSystem {
    public static void main(String[] args) {
        // Create a hospital
        Hospital hospital = new Hospital("City Hospital");
        
        // Create staff (doctor and nurse) and patients
        Doctor doc1 = new Doctor("Alice Smith", "Cardiology", "Morning");
        Nurse nurse1 = new Nurse("Bob Jones", "ER", "Night");
        Patient patient1 = new Patient("John Doe", 30);
        Patient patient2 = new Patient("Jane Doe", 25);
        
        // Add staff and patients to the hospital
        hospital.addStaff(doc1);
        hospital.addStaff(nurse1);
        hospital.addPatient(patient1);
        hospital.addPatient(patient2);
        
        // Make an appointment
        Appointment appt1 = new Appointment(doc1, patient1, "2025-10-12 09:00");
        if (hospital.addAppointment(appt1)) {
            System.out.println("Appointment added: " + appt1.getInfo());
        } else {
            System.out.println("Failed to add appointment.");
        }
        
        // Attempt a conflicting appointment (same doctor and time)
        Appointment appt2 = new Appointment(doc1, patient2, "2025-10-12 09:00");
        if (!hospital.addAppointment(appt2)) {
            System.out.println("Could not add appt2 (conflict detected).");
        }
        
        // List all staff
       System.out.println("\nStaff List:");
       Staff[] staff = hospital.getStaff();
       for(int i = 0; i < hospital.getStaffCount(); i++){staff[i].displayInfo();}
        
        // List all patients
        System.out.println("\nPatient List:");
        Patient[] patients = hospital.getPatients();
        for(int i = 0; i < hospital.getPatientCount(); i++){patients[i].displayInfo();}
        
        // List all appointments
        System.out.println("\nAppointments:");
        Appointment[] appointments = hospital.getAppointments();
        for(int i = 0; i < hospital.getAppointmentCount(); i++){System.out.println(appointments[i].getInfo());}
}
}
