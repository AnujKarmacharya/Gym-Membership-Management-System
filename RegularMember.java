/**
 * Represents a standard gym member with tiered pricing plans and upgrade eligibility.
 *
 * @author Anuj Karmacharya
 * @version 26.0.1
 */
public class RegularMember extends GymMember {
    
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private final String referralSource;
    private String plan;
    private double price;
    
    public RegularMember(int id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.attendanceLimit = 30;
        this.isEligibleForUpgrade = false;
        this.plan = "Basic";
        this.price = 6500.0;
        this.removalReason = "";
        this.referralSource = referralSource != null ? referralSource : "None";
    }
    
    // --- GETTERS ---
    public int getAttendanceLimit() { return attendanceLimit; }
    public boolean isEligibleForUpgrade() { return isEligibleForUpgrade; }
    public String getRemovalReason() { return removalReason; }
    public String getReferralSource() { return referralSource; }
    public String getPlan() { return plan; }
    public double getPrice() { return price; }
    
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5.0;
        if (this.attendance >= attendanceLimit) {
            this.isEligibleForUpgrade = true;
        }
    }
    
    public double getPlanPrice(String planName) {
        switch (planName.toLowerCase()) {
            case "basic": return 6500.0;
            case "standard": return 12500.0;
            case "deluxe": return 18500.0;
            default: return -1.0;
        }
    }
    
    public String upgradePlan(String newPlan) {
        if (this.attendance < attendanceLimit) {
            return "Upgrade Denied: You need at least " + attendanceLimit + " attendance days to upgrade.";
        }
        if (this.plan.equalsIgnoreCase(newPlan)) {
            return "Notice: You are already subscribed to the " + newPlan + " plan.";
        }
        
        double newPrice = getPlanPrice(newPlan);
        if (newPrice < 0) {
            return "Error: Invalid plan selected.";
        }
        
        this.plan = newPlan;
        this.price = newPrice;
        return "Success! Plan upgraded to " + newPlan + " (New Price: NPR " + newPrice + ").";
    }
    
    public void revertRegularMember(String reason) {
        super.resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "Basic";
        this.price = 6500.0;
        this.removalReason = reason != null ? reason : "Unspecified";
    }
    
    @Override
    public void displayMember() {
        super.displayMember();
        System.out.println("Plan Tier: " + plan + " (NPR " + price + ")");
        System.out.println("Referral Source: " + referralSource);
        System.out.println("Upgrade Eligible: " + (isEligibleForUpgrade ? "Yes" : "No"));
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}