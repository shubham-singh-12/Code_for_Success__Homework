package FindTheOutput;

public class OutputTwo {
    static void main(String[] args) {

        int a = 5;
        int b = a++ + ++a;
        int c = --a - a--;

        System.out.println("a = " + a);                 // 5
        System.out.println("b = " + b);                 // 12
        System.out.println("c = " + c);                 // 0
    }
}
