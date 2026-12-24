public class OutputThree {
    public static void main(String[] args) {
        
        byte b = 127;
        b++;
        System.out.println(b);              // -128

        byte c = (byte) 200;
        System.out.println(c);              // -56
    }
}