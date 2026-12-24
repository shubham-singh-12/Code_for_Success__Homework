public class OutputFour {
    public static void main(String[] args) {

        int max = Integer.MAX_VALUE;
        System.out.println(max);                // 2147483647
        System.out.println(max + 1);            // -2147483648
        System.out.println(max + 1L);           // 2147483648
    }
}