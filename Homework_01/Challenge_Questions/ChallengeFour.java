import java.math.BigDecimal;

public class ChallengeFour {
    public static void main(String[] args) {

        double wallet = 1.10;

        // 1. Using double only
        wallet = wallet - 0.20;
        wallet = wallet - 0.20;
        wallet = wallet - 0.20;

        // Result: 0.5000000000000002
        System.out.println("Result: " + wallet);



        // ======================================================
        // 2. Using BigDecimal
        BigDecimal originalWalletValue = new BigDecimal("1.10");
        BigDecimal deductionValue = new BigDecimal("0.20");

        originalWalletValue = originalWalletValue.subtract(deductionValue);
        originalWalletValue = originalWalletValue.subtract(deductionValue);
        originalWalletValue = originalWalletValue.subtract(deductionValue);

        // Result (using BigDecimal): 0.50
        System.out.println("Result (using BigDecimal): " + originalWalletValue);
    }
}