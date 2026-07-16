/**
 * StandardVisitor.java
 * Subclass of ArtGalleryVisitor 
 * @author Ishika Bhattarai
 */
public class StandardVisitor extends ArtGalleryVisitor {
    private boolean isEligibleForDiscountUpgrade;
    private final int visitLimit = 5;
    private float discountPercent;
    /**
     * Constructors for StandardVisitor
     * @param visitorId ID of the visitor
     * @param fullName Full name of the visitor
     * @param gender Gender of the visitor
     * @param contactNumber Contact number
     * @param registrationDate Registration date
     * @param ticketCost Ticket cost
     * @param ticketType Type of ticket
     */
    public StandardVisitor(int visitorId, String fullName, String gender, String contactNumber,String registrationDate, double ticketCost, String ticketType) {
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType);
        this.isEligibleForDiscountUpgrade = false;
        this.discountPercent = 0.10f;
    }
    public boolean isEligibleForDiscountUpgrade() {
        return isEligibleForDiscountUpgrade;
    }
    public int getVisitLimit() {
        return visitLimit;
    }
    public float getDiscountPercent() {
        return discountPercent;
    }
    /**
     * Checks if the visitor qualifies for a discount upgrade
     * @return true if eligible
     */
    public boolean checkDiscountUpgrade() {
        if (visitCount >= visitLimit) {
            isEligibleForDiscountUpgrade = true;
            discountPercent = 0.15f;
        }
        return isEligibleForDiscountUpgrade;
    }
    /**
     * Processes a product purchase
     */
    @Override
    public String buyProduct(String artworkName, double artworkPrice) {
        if (!isActive) {
            return "Please log in before making a purchase.";
        }

        if (isBought && this.artworkName.equalsIgnoreCase(artworkName)) {
            return "This artwork has already been purchased.";
        }
        this.artworkName = artworkName;
        this.artworkPrice = artworkPrice;
        this.isBought = true;
        this.buyCount++;
        return "Purchase successful: " + artworkName;
    }
    /**
     * Calculates discount based on visitor status
     */
    @Override
    public double calculateDiscount() {
        if (!isBought) {
            return 0;
        }
        checkDiscountUpgrade();
        discountAmount = artworkPrice * discountPercent;
        finalPrice = artworkPrice - discountAmount;
        return discountAmount;
    }
    /**
     * Calculates reward points after purchase
     */
    @Override
    public double calculateRewardPoint() {
        if (!isBought) {
            return 0;
        }

        rewardPoints += finalPrice * 5;
        return rewardPoints;
    }

    /**
     * Cancels the product and processes refund
     */
    @Override
    public String cancelProduct(String artworkName, String cancellationReason) {
        if (cancelCount >= cancelLimit) {
            terminateVisitor();
            return "Cancellation limit reached. Visitor account has been terminated.";
        }
        if (buyCount <= 0) {
            return "No product has been purchased to cancel.";
        }
        if (!this.artworkName.equalsIgnoreCase(artworkName)) {
            return "Incorrect artwork name provided.";
        }
        refundableAmount = artworkPrice - (artworkPrice * 0.10);
        rewardPoints -= finalPrice * 5;
        cancelCount++;
        buyCount--;
        isBought = false;
        this.artworkName = null;
        this.cancellationReason = cancellationReason;
        return "Product cancelled. Refundable amount: Rs. " + refundableAmount;
    }
    /**
     * Terminates the visitor account
     */
    private void terminateVisitor() {
        isActive = false;
        isEligibleForDiscountUpgrade = false;
        visitCount = 0;
        cancelCount = 0;
        rewardPoints = 0;
    }
    /**
     * Displays bill of the artwork
     */
    @Override
    public void generateBill() {
        if (!isBought) {
            System.out.println("No purchase to generate bill.");
            return;
        }
        System.out.println("\n--- Art Gallery Bill ---");
        System.out.println("Visitor ID: " + visitorId);
        System.out.println("Visitor Name: " + fullName);
        System.out.println("Artwork Name: " + artworkName);
        System.out.println("Artwork Price: Rs. " + artworkPrice);
        System.out.println("Discount Amount: Rs. " + discountAmount);
        System.out.println("Final Price: Rs. " + finalPrice);
    }

    
    @Override
public String getDisplayDetails() {
    return super.getDisplayDetails()
         + "Artwork Name: " + (artworkName != null ? artworkName : "None") + "\n"
         + "Artwork Price: Rs. " + artworkPrice + "\n"
         + "Discount Amount: Rs. " + discountAmount + "\n"
         + "Final Price: Rs. " + finalPrice + "\n"
         + "Reward Points: " + rewardPoints + "\n"
         + "Cancellation Reason: " + (cancellationReason != null ? cancellationReason : "N/A") + "\n";
}

    
    /**
     * Displays visitor details including subclass values
     */
    @Override
    public void display() {
        super.display();
        System.out.println("Eligible for Discount Upgrade: " + isEligibleForDiscountUpgrade);
        System.out.println("Visit Limit: " + visitLimit);
        System.out.println("Discount Percent: " + discountPercent);
    }
}
