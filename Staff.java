public abstract class Staff extends Person {
    protected String schedule;
    private static int nextStaffId = 1; // the sequence for staff id 
    
    public Staff(String name, String schedule){super("S" + nextStaffId, name); this.schedule = schedule;nextStaffId++;}
    public String getSchedule() {return schedule;}
    
    // no need to implement displayInfo here subclasses will override
}
