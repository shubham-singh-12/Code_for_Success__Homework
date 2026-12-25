package FindTheOutput;

public class OutputFifteen {
    static void main(String[] args) {

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 4; j++) {
                if (j <= 4 - i) {
                    System.out.println(" ");
                } else {
                    System.out.println(i + " ");
                }
            }
            System.out.println();
        }
    }
}

// OUTPUT
/*



1



2
2


3
3
3

4
4
4
4
 */