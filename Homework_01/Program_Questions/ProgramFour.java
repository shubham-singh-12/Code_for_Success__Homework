public class ProgramFour {
 public static void main(String[] args) {
    
    float givenCelsius = 36.6F;

    float firstFahrenheit;
    float secondFahrenheit;

    firstFahrenheit = (float) (givenCelsius * 9 / 5 + 32);
    System.out.println("Formula 1: " + givenCelsius + "°C is: " + firstFahrenheit + "°F");

    secondFahrenheit = (float) (9 / 5 * givenCelsius + 32);
    System.out.println("Formula 2: " + givenCelsius + "°C is: " + secondFahrenheit + "°F");
 }   
}