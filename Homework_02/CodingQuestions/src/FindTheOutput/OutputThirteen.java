package FindTheOutput;

public class OutputThirteen {
    static void main(String[] args) {

        for (int i = 1; i < 100; i *= 3) {
            System.out.println(i + " ");    // 1 3 9 27 81
        }
        System.out.println();

        for (char c = 'a'; c <= 'z'; c += 5){
            System.out.println(c);          // a f k p u z
        }
        System.out.println();

        for (int i = 0, j = 10; i <= j; i += 3, j -= 2) {
            System.out.println(i + ":" + j + " ");
            // 0:10     3:8     6:6
        }
        System.out.println();
    }
}
