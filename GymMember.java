/**
 * Abstract base class serving as the blueprint for all gym memberships.
 * Enforces common state and behavior across specific member tiers.
 *
 * @author Anuj Karmacharya
 * @version 26.0.1
 */
public abstract class GymMember {
    
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String dob;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    
    public GymMember(int id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.dob = dob;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0.0;
        this.activeStatus = false;
    }
    
    // Abstract contract to be implemented by subclass tiers
    public abstract void markAttendance();
    
    // --- GETTERS ---
    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getGender() { return gender; }
    public String getDOB() { return dob; }
    public String getMembershipStartDate() { return membershipStartDate; }
    public int getAttendance() { return attendance; }
    public double getLoyaltyPoints() { return loyaltyPoints; }
    public boolean isActiveStatus() { return activeStatus; }
    
    // --- STATE MANAGEMENT METHODS ---
    public String activateMembership() {
        if (!activeStatus) {
            activeStatus = true;
            return name + " (" + id + ") membership has been successfully activated.";
        }
        return name + " (" + id + ") is already active.";
    }
    
    public String deactivateMembership() {
        if (activeStatus) {
            activeStatus = false;
            return name + " (" + id + ") membership has been deactivated.";
        }
        return name + " (" + id + ") is already inactive.";
    }
    
    public void resetMember() {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0.0;
    }
    
    public void displayMember() {
        System.out.println("=== MEMBER PROFILE [" + id + "] ===");
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Gender: " + gender);
        System.out.println("DOB: " + dob);
        System.out.println("Start Date: " + membershipStartDate);
        System.out.println("Attendance Count: " + attendance);
        System.out.println("Loyalty Points: " + loyaltyPoints);
        System.out.println("Status: " + (activeStatus ? "Active" : "Inactive"));
    }
}