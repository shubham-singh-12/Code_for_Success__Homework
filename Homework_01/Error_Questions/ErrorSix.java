public class ErrorSix {
 public static void main(String[] args) {
    
    final int MAX_SEATS = 100;

    // ❌ WRONG line (cannot reassign a final variable)
    // MAX_SEATS = 200;

    // ✅ CORRECT: Use the constant directly or declare a non-final variable if it needs to change
    System.out.println(MAX_SEATS);              // 100
 }   
}