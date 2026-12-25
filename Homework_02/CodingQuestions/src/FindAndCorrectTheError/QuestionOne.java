package FindAndCorrectTheError;

public class QuestionOne {
    static void main(String[] args) {

        int x = 10;

//        ❌ WRONG CODE
/*
        if (x = 10) {
            System.out.println("ten");
        }
*/

//         ✅ CORRECT CODE
        if (x == 10) {
            System.out.println("ten");
        }
    }
}
