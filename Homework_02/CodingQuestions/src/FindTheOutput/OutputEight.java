package FindTheOutput;

public class OutputEight {
    static void main(String[] args) {

        int x = 15;

        if (x > 20)
            System.out.println("A");
            System.out.println("B");                    // B

        if (x > 10) {
            System.out.println("C");                    // C
        }

        if (x > 10) {
            if (x > 50)
                System.out.println("D");
            else
                System.out.println("E");                    // E
        }
    }
}
