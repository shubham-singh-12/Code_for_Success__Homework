package FindTheOutput;

public class OutputEleven {
    static void main(String[] args) {

        int n = 4096;
        int count = 0;
        int sum = 0;
        int product = 1;

        while (n > 0) {
            int digit = n % 10;
            count++;
            sum += digit;
            product *= digit;
            n /= 10;
        }

        System.out.println(count + " " + sum + " " + product);
        // 4  19  0
    }
}
