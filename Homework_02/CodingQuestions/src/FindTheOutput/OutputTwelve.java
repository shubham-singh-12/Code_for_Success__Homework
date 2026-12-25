package FindTheOutput;

public class OutputTwelve {
    static void main(String[] args) {

        int i = 10;

        do {
            System.out.println(i + " ");                    // 10
            i += 5;
        } while (i < 20);
        System.out.println();

        while (i < 20) {
            System.out.println(i + " ");                    // 15
            i += 5;
        }
        System.out.println("i = " + i);                     // i = 20
    }
}
