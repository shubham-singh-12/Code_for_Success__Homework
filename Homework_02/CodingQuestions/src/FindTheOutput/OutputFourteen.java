package FindTheOutput;

public class OutputFourteen {
    static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) {
                continue;
            }
            if (i == 0) {
                break;
            }
            System.out.println(i + " ");                // 1 2 4 5 7 8 10
        }
        System.out.println();
    }
}
