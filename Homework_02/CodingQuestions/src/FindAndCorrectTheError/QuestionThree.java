package FindAndCorrectTheError;

public class QuestionThree {
    static void main(String[] args) {

//        ❌ WRONG CODE
//        long code = 2;

//        ✅ CORRECT CODE
        int code = 2;
        switch (code) {
            case 1:
                System.out.println("one");
                break;
            case 2:
                System.out.println("two");              // two
        }
    }
}
