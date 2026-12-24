public class ErrorFour {
 public static void main(String[] args) {
    
    byte b = 10;

    // ❌ WRONG line
    // b = b + 5;

    // ✅ CORRECT line
    b = (byte) (b + 5);

    System.out.println(b);                  // 15
 }   
}