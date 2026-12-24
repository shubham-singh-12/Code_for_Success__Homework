public class ProgramEight {
 public static void main(String[] args) {
    
    int number = 852;

    int lastDigit, firstDigit, middleDigit, sumOfAllDigits;

    lastDigit = number % 10;
    firstDigit = number / 100;
    middleDigit = (number / 10) % 10;
    sumOfAllDigits = firstDigit + middleDigit + lastDigit;

    System.out.println("Last Digit: " + lastDigit);
    System.out.println("First Digit: " + firstDigit);
    System.out.println("Middle Digit: " + middleDigit);
    System.out.println("Sum of all Digits: " + sumOfAllDigits);
 }   
}