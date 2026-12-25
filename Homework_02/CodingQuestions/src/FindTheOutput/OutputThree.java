package FindTheOutput;

public class OutputThree {
    static void main(String[] args) {

        byte b = 120;
        b += 10;
        System.out.println(b);                  // -126

        int x = 7;
        x /= 2.0;
        System.out.println(x);                  // 3

        char ch = 'a';
        ch -= 32;
        System.out.println(ch);                 // A

        int y = 4;
        y *= y + 1;
        System.out.println(y);                  // 20
    }
}
