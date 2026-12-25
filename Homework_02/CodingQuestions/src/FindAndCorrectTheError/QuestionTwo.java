package FindAndCorrectTheError;

public class QuestionTwo {
    static void main(String[] args) {

        int age = 25;

//        ❌ WRONG CODE
//        boolean young = 18 < age < 30;

//        ✅ CORRECT CODE
        boolean young = (age > 18) && (age < 30);
        System.out.println(young);                  // true
    }
}
