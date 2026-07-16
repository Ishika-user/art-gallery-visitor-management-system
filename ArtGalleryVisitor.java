/**
 * Abstract class representing a Art Gallery Visitor
 * @author Ishika Bhattarai
 */
public abstract class ArtGalleryVisitor {
    protected int visitorId;
    protected String fullName;
    protected String gender;
    protected String contactNumber;
    protected String registrationDate;
    protected double ticketCost;
    protected String ticketType;
    protected int visitCount;
    protected double rewardPoints;
    protected final int cancelLimit;
    protected int cancelCount;
    protected String cancellationReason;
    protected double refundableAmount;
    protected boolean isActive;
    protected boolean isBought;
    protected int buyCount;
    protected double finalPrice;
    protected double discountAmount;
    protected String artworkName;
    protected double artworkPrice;
    /**
     * Constructor for ArtGalleryVisitor
     */
    public ArtGalleryVisitor(int visitorId, String fullName, String gender, String contactNumber,String registrationDate, double ticketCost, String ticketType) {
        this.visitorId = visitorId;
        this.fullName = fullName;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.registrationDate = registrationDate;
        this.ticketCost = ticketCost;
        this.ticketType = ticketType;
        this.visitCount = 0;
        this.rewardPoints = 0;
        this.cancelCount = 0;
        this.cancellationReason = "";
        this.refundableAmount = 0;
        this.isActive = false;
        this.isBought = false;
        this.buyCount = 0;
        this.finalPrice = 0;
        this.discountAmount = 0;
        this.artworkName = null;
        this.artworkPrice = 0;
        this.cancelLimit= 3;
    }
    // Accessor methods
    public int getVisitorId(){
        return visitorId;
    }
    public String getFullName()
    {
        return fullName; 
    }
    public String getGender()
    { return gender; 
    }
    public String getContactNumber()
    { 
        return contactNumber; 
    }
    public String getRegistrationDate() 
    {
        return registrationDate;
    }
    public double getTicketCost()
    { return ticketCost;
    }
    public String getTicketType() 
    { 
        return ticketType;
    }
    public int getVisitCount()
    { 
        return visitCount; 
    }
    public double getRewardPoints() 
    {
        return rewardPoints; 
    }
    public int getCancelLimit() 
    { 
        return cancelLimit;
    }
    public int getCancelCount()
    {
        return cancelCount; 
    }
    public String getCancellationReason()
    {
        return cancellationReason;
    }
    public double getRefundableAmount()
    {
        return refundableAmount;
    }
    public boolean getIsActive()
    {
        return isActive;
    }
    public boolean getIsBought()
    { 
        return isBought; 
    }
    public int getBuyCount() 
    { 
        return buyCount;
    }
    public double getFinalPrice() 
    { 
        return finalPrice;
    }
    public double getDiscountAmount()
    {
        return discountAmount;
    }
    public String getArtworkName()
    {
        return artworkName;
    }
    public double getArtworkPrice()
    {
        return artworkPrice; 
    }

    // Mutator methods
    public void setFullName(String fullName)
    { 
        this.fullName = fullName; 
    }
    public void setGender(String gender)
    { 
        this.gender = gender;
    }
    public void setContactNumber(String contactNumber) 
    {
        this.contactNumber = contactNumber;
    }
    /**
     * Logs a gallery visit
     */
    public void logVisit() {
        this.visitCount++;
        this.isActive = true;
    }
    // Abstract methods to be implemented by child class
    public abstract String buyProduct(String artworkName, double artworkPrice);
    public abstract double calculateDiscount();
    public abstract double calculateRewardPoint();
    public abstract String cancelProduct(String artworkName, String cancellationReason);
    public abstract void generateBill();
    /**
     * Displays all visitor details
     * @author Ishika bhattarai
     */
    public void display() {
        System.out.println(getDisplayDetails());
    }
    /**
 * This method is used to display visitor information in a readable format
 * within the GUI's output area.
 *
 * @return A string with labeled visitor attributes including ID, name,
 *         contact info, registration details, ticket info, visit history,
 *         purchase data, and artwork information.
 */
    public String getDisplayDetails() {
        return "Visitor ID: " + visitorId + "\n"
             + "Full Name: " + fullName + "\n"
             + "Gender: " + gender + "\n"
             + "Contact Number: " + contactNumber + "\n"
             + "Registration Date: " + registrationDate + "\n"
             + "Ticket Type: " + ticketType + "\n"
             + "Ticket Cost: Rs. " + ticketCost + "\n"
             + "Visit Count: " + visitCount + "\n"
             + "Reward Points: " + rewardPoints + "\n"
             + "Cancel Count: " + cancelCount + "\n"
             + "Cancellation Reason: " + cancellationReason + "\n"
             + "Refundable Amount: Rs. " + refundableAmount + "\n"
             + "Is Active: " + isActive + "\n"
             + "Is Bought: " + isBought + "\n"
             + "Buy Count: " + buyCount + "\n"
             + "Final Price: Rs. " + finalPrice + "\n"
             + "Discount Amount: Rs. " + discountAmount + "\n"
             + "Artwork Name: " + artworkName + "\n"
             + "Artwork Price: Rs. " + artworkPrice + "\n";
    }
    
}
