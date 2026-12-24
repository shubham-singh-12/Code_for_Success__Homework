public class OutputTen {
    public static void main(String[] args) {
        
        int a = 1_000_000;
        long b = a * a;
        long c = (long) a * a;

        System.out.println(b);          // -727379968
        System.out.println(c);          // 1000000000000
    }
}