/**
 * Represents a VIP gym member with personal trainer privileges and fee discounting.
 *
 * @author Anuj Karmacharya
 * @version 26.0.1
 */
public class PremiumMember extends GymMember {
    
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.premiumCharge = 50000.0;
        this.paidAmount = 0.0;
        this.isFullPayment = false;
        this.discountAmount = 0.0;
        this.personalTrainer = personalTrainer != null ? personalTrainer : "Unassigned";
    }
    
    // --- GETTERS ---
    public double getPremiumCharge() { return premiumCharge; }
    public String getPersonalTrainer() { return personalTrainer; }
    public boolean isFullPayment() { return isFullPayment; }
    public double getPaidAmount() { return paidAmount; }
    public double getDiscountAmount() { return discountAmount; }
    
    public String payDueAmount(double amount) {
        if (amount <= 0) {
            return "Error: Payment amount must be greater than zero.";
        }
        if (this.isFullPayment) {
            return "Notice: Your premium membership is already fully paid. Thank you!";
        }
        
        double remaining = premiumCharge - this.paidAmount;
        if (amount > remaining) {
            return "Error: Amount exceeds remaining balance. Due amount is NPR " + remaining;
        }
        
        this.paidAmount += amount;
        remaining = premiumCharge - this.paidAmount;
        
        if (remaining == 0) {
            this.isFullPayment = true;
            calculateDiscount(); // Automatically apply VIP discount benefit upon completion
            return "Success! Full payment completed. A 10% VIP discount benefit has been recorded.";
        }
        return "Payment of NPR " + amount + " accepted. Remaining balance: NPR " + remaining;
    }
    
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 10.0; // VIP members earn double loyalty points
    }
    
    public double calculateDiscount() {
        if (this.isFullPayment) {
            if (this.discountAmount == 0.0) {
                this.discountAmount = 0.10 * premiumCharge; // 10% discount benefit
            }
            return this.discountAmount;
        }
        return 0.0;
    }
    
    public void revertPremiumMember() {
        super.resetMember();
        this.personalTrainer = "Unassigned";
        this.isFullPayment = false;
        this.paidAmount = 0.0;
        this.discountAmount = 0.0;
    }
    
    @Override
    public void displayMember() {
        super.displayMember();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Total Paid: NPR " + paidAmount + " / NPR " + premiumCharge);
        System.out.println("Payment Status: " + (isFullPayment ? "Fully Paid" : "Balance Due"));
        if (isFullPayment) {
            System.out.println("VIP Discount Applied: NPR " + discountAmount);
        }
    }
}