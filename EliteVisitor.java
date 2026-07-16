/**
 * EliteVisitor.java
 * Subclass of ArtGalleryVisitor
 * @author Ishika Bhattarai
 */
public class EliteVisitor extends ArtGalleryVisitor {
    private boolean assignedPersonalArtAdvisor;
    private boolean exclusiveEventAccess;
    /**
       * Constructors for EliteVisitor
     * @param visitorId ID of the visitor
     * @param fullName Full name of the visitor
     * @param gender Gender of the visitor
     * @param contactNumber Contact number
     * @param registrationDate Registration date
     * @param ticketCost Ticket cost
     * @param ticketType Type of ticket
     */
    public EliteVisitor(int visitorId, String fullName, String gender, String contactNumber, String registrationDate, double ticketCost, String ticketType) {
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        this.assignedPersonalArtAdvisor = false;
        this.exclusiveEventAccess = false;
    }
    /**
     *Checks and assigns a personal art advisor if rewardPoints is greater than 5000
     * returns true if assigned otherwise returns false
     */
    public boolean isAssignedPersonalArtAdvisor() {
        if (rewardPoints > 5000) {
            assignedPersonalArtAdvisor = true;
        }
        return assignedPersonalArtAdvisor;
    }
    /**
    * Assigns a personal art advisor
    */
    public void assignPersonalArtAdvisor() {
        this.assignedPersonalArtAdvisor = true;
    }
    
    /**
     * Checks and enables exclusive event access
     * @returns true if they are eligible otherwise returns false
     */
    public boolean hasExclusiveEventAccess() {
        if (assignedPersonalArtAdvisor) {
            exclusiveEventAccess = true;
        }
        return exclusiveEventAccess;
    }
    /**
     * Terminates the visitor account
     */
    private void terminateVisitor() {
        super.visitCount = 0;
        super.cancelCount = 0;
        super.rewardPoints = 0;
        this.assignedPersonalArtAdvisor = false;
        this.exclusiveEventAccess = false;
        super.isActive = false;
    }
    /**
     * Cancels the purchased product and processes the refund.
     * If cancellation limit is reached, the Visitor's account will be terminated
     * @param artworkName The name of the artwork that needs to be cancelled
     * @param cancellationReason The reason for cancelling the purchase
     * @return A default message indicating the reason for cancellation
     */
    @Override
    public String cancelProduct(String artworkName, String cancellationReason) {
        if (super.cancelCount >= super.cancelLimit) {
            terminateVisitor();
            return "Cancellation limit reached. Visitor account has been terminated.";
        }
        if (super.buyCount <= 0) {
            return "No product has been purchased to cancel.";
        }
        if (!super.artworkName.equalsIgnoreCase(artworkName)) {
            return "Incorrect artwork name provided for cancellation.";
        }
        super.refundableAmount = super.artworkPrice - (super.artworkPrice * 0.05); // 5% fee
        super.rewardPoints -= super.finalPrice * 10;
        super.cancelCount++;
        super.buyCount--;
        super.isBought = false;
        super.artworkName = null;
        super.cancellationReason = cancellationReason;
        return "Product cancelled. Refundable amount: Rs. " + super.refundableAmount;
    }
    /**
     * Calculates 40% discount for Elite visitors
     * @return discount amount
     */
    @Override
    public double calculateDiscount() {
        if (!super.isBought) {
            return 0;
        }
        super.discountAmount = super.artworkPrice * 0.40;
        super.finalPrice = super.artworkPrice - super.discountAmount;
        return super.discountAmount;
    }
    /**
     * Calculates reward points
     * @return updated reward points
     */
    @Override
    public double calculateRewardPoint() {
        if (!super.isBought) {
            return 0;
        }
        super.rewardPoints += super.finalPrice * 10;
        return super.rewardPoints;
    }
    /**
     * @param artworkName  Artwork name
     * @param artworkPrice Artwork price
     * @return artwork has been purchased message
     */
    @Override
    public String buyProduct(String artworkName, double artworkPrice) {
        if (!super.isActive) {
            return "Please log in before making a purchase.";
        }
        if (super.isBought && super.artworkName.equalsIgnoreCase(artworkName)) {
            return "This artwork has already been purchased.";
        }
        super.artworkName = artworkName;
        super.artworkPrice = artworkPrice;
        super.isBought = true;
        super.buyCount++;
        return "Purchase successful: " + artworkName;
    }
    /**
     * Displays the bill with visitor name and artwork name
     */
    @Override
    public void generateBill() {
        if (!super.isBought) {
            System.out.println("No purchase to generate bill.");
            return;
        }
        
        System.out.println(" Art Gallery Bill");
        System.out.println("Visitor ID: " + super.visitorId);
        System.out.println("Visitor Name: " + super.fullName);
        System.out.println("Artwork Name: " + super.artworkName);
        System.out.println("Artwork Price: Rs " + super.artworkPrice);
        System.out.println("Discount Amount: Rs " + super.discountAmount);
        System.out.println("Final Price: Rs " + super.finalPrice);
    }
    /**
     * Displays all of the details of the Elite Visitor
     */
    @Override
    public void display() {
        super.display();
        System.out.println("Assigned Personal Art Advisor: " + this.assignedPersonalArtAdvisor);
        System.out.println("Exclusive Event Access: " + this.exclusiveEventAccess);
    }

/**
 * Overrides the superclass method to include additional EliteVisitor-specific details.
 * Combines basic visitor information from the superclass with extra fields such as
 * artwork details, discount, rewards, cancellation reason, and exclusive privileges.
 *
 * @return A formatted string that includes both general and elite visitor details.
 */

    @Override
    public String getDisplayDetails() {
        return super.getDisplayDetails()
             + "Artwork Name: " + (artworkName != null ? artworkName : "None") + "\n"
             + "Artwork Price: Rs. " + artworkPrice + "\n"
             + "Discount Amount: Rs. " + discountAmount + "\n"
             + "Final Price: Rs. " + finalPrice + "\n"
             + "Reward Points: " + rewardPoints + "\n"
             + "Cancellation Reason: " + (cancellationReason != null ? cancellationReason : "N/A") + "\n"
             + "Assigned Personal Art Advisor: " + assignedPersonalArtAdvisor + "\n"
             + "Exclusive Event Access: " + exclusiveEventAccess + "\n";
    }
    

}
