public class ChallengeTwo {
 public static void main(String[] args) {
    
    double price = 899.50;
    int quantity = 3;

    double subtotal, discount, amountAfterDiscount, GST, finalAmount;
    
    int cutAmount;
    long roundedAmount;

    subtotal = price * quantity;
    discount = (subtotal * 12) / 100;
    amountAfterDiscount = subtotal - discount;
    GST = (amountAfterDiscount * 18) / 100;
    finalAmount = amountAfterDiscount + GST;

    cutAmount = (int) finalAmount;
    roundedAmount = Math.round(finalAmount);

    System.out.println("Subtotal__________________: Rs. " + subtotal);
    System.out.println("Discount__________________: Rs. " + discount);
    System.out.println("Amount after discount_____: Rs. " + amountAfterDiscount);
    System.out.printf("GST_______________________: Rs. %.2f\n", GST);
    System.out.printf("Final Amount______________: Rs. %.2f\n", finalAmount);
    System.out.println("Final Amount (int)________: Rs. " + cutAmount);
    System.out.println("Final Amount (Round)______: Rs. " + roundedAmount);
 }   
}