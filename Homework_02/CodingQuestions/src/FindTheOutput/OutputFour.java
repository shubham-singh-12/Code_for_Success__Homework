package FindTheOutput;

public class OutputFour {
    static void main(String[] args) {

        int x = 10;
        boolean r = (x > 5) || (++x > 0);
        System.out.println(r + " " + x);                    // true 10

        r = (x < 5) && (x++ > 0);
        System.out.println(r + " " + x);                    // false 10

        r = !(x > 5) || x == 11;
        System.out.println(r + " " + x);                    // false 10
    }
}
