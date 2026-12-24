public class ProgramNine {
    public static void main(String[] args) {

        char letter = 'm';

        int unicodeValue;
        char nextLetter, uppercaseLetter;

        unicodeValue = (int) (letter);
        nextLetter = (char) (letter + 1);
        uppercaseLetter = (char) (letter - 32);

        System.out.println("Unicode Value is: " + unicodeValue);
        System.out.println("Next Letter: " + nextLetter);
        System.out.println("Uppercase Letter: " + uppercaseLetter);
    }
}