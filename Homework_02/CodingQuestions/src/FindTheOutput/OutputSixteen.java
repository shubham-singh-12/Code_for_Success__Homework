package FindTheOutput;

public class OutputSixteen {
    static void main(String[] args) {

        int total = 0;
        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    continue outer;
                }
                if (i == 3) {
                    break outer;
                }
                total += 1 * 10 + j;
            }
        }
        System.out.println("total = " + total);

        for (int k = 1; k <= 3; k++) {
            switch (k) {
                case 2:
                    System.out.println("two");
                    break;
                default:
                    System.out.println("k = " + k);
            }
        }
    }
}


// OUTPUT
/*
total = 22
k = 1
two
k = 3
 */