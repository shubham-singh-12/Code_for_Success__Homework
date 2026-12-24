public class ProgramSix {
    public static void main(String[] args) {
        
        byte a = 25;
        byte b = 40;

        // =======================================================
        // Swap using 3rd variable
        byte c;
        c = a;
        a = b;
        b = c;
        System.out.println("===== Swap using 3rd Variable =====");
        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println();

        // =======================================================
        // Swap without using 3rd variable
        a = (byte) (a + b);
        b = (byte) (a - b);
        a = (byte) (a - b);
        System.out.println("===== Swap without using 3rd Variable =====");
        System.out.println("a:" + a);
        System.out.println("b:" + b);
    }
}