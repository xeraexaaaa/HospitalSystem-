public class Department {
    private String name;
    private String code;
    private Staff[] staffList;
    private int staffCount;
    private static final int MAX_STAFF = 20;

    public Department(String name, String code){this.name = name;this.code = code;this.staffList = new Staff[MAX_STAFF];this.staffCount = 0;}

    public String getName(){return name;}
    public String getCode(){return code;}
    public int getStaffCount(){return staffCount;}

    public boolean addStaff(Staff s){if(s == null || staffCount >= MAX_STAFF) return false;staffList[staffCount++] = s;return true;}

    public boolean removeStaff(String id) {
        for(int i = 0; i < staffCount; i++) {
            if(staffList[i].getId().equals(id)) {
                for(int j = i; j < staffCount - 1; j++) {
                    staffList[j] = staffList[j + 1];}
                staffList[--staffCount] = null;
                return true;}}return false;}

    public Staff findStaff(String id){
        for(int i = 0; i < staffCount; i++){if(staffList[i].getId().equals(id)) return staffList[i];}return null;}

    public void listStaff(){
        System.out.println("Department: " + name + " (" + code + ")");
        if(staffCount == 0){ System.out.println("  No staff members assigned.");
        }else{for(int i = 0; i < staffCount; i++){staffList[i].displayInfo();}}
    }
}
