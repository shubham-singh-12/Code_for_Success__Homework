public class ProgramFive {
    public static void main(String[] args) {
        
        int principal = 25000;
        float rate = 6.5F;
        byte years = 4;

        float simpleInterest;
        float totalAmount;

        simpleInterest = (principal * rate * years) / 100;
        System.out.println("Simple Interest: " + simpleInterest);

        totalAmount = (principal + simpleInterest);
        System.out.println("Total Amount: " + totalAmount);
    }
}