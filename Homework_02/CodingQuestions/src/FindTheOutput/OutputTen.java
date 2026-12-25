package FindTheOutput;

public class OutputTen {
    static void main(String[] args) {

        String size = "M";
        int price = switch (size) {
            case "S" -> 199;
            case "M", "L" -> {
                int base = 249;
                yield base + 50;
            }
            default -> 399;
        };
        System.out.println("Price: " + price);              // Price: 299

        char grade = 'C';
        switch (grade) {
            case 'A', 'B' -> System.out.println("Great");
            case 'C' -> System.out.println("Good");             // Good
            default -> System.out.println("Work hard");
        }
    }
}
