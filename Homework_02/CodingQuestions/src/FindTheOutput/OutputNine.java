package FindTheOutput;

public class OutputNine {
    static void main(String[] args) {

        int day = 5;

        switch (day) {
            case 1:
                System.out.println("Mon");
            default:
                System.out.println("Holiday");              // Holiday
            case 6:
                System.out.println("Sat");                  // Sat
            case 7:
                System.out.println("Sun");                  // Sun
                break;
            case 2:
                System.out.println("Tue");
        }
    }
}
