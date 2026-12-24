public class ProgramTwelve {
    public static void main(String[] args) {

        int amountInPaise = 12345;

        int rupees;
        int paisa;

        rupees = amountInPaise / 100;
        paisa = amountInPaise % 100;

        System.out.println("Rs. " + rupees + " and " + paisa + " paisa");
    }
}