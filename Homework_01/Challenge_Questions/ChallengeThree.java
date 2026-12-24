public class ChallengeThree {
    public static void main(String[] args) {

        int age = 20;

        int secondsInInt = age * 365 * 24 * 60 * 60;
        long secondsInLong = (long) age * 365 * 24 * 60 * 60;

        System.out.println("Age is years: " + age);
        System.out.println("Age in seconds (int): " + secondsInInt);
        System.out.println("Age in seconds (long): " + secondsInLong);
    }
}