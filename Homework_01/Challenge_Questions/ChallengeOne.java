public class ChallengeOne {
    public static void main(String[] args) {

        int millisPerDay = 24 * 60 * 60 * 1000;

        // Find Max full day that DO fit (24 hrs)
        // +1 gives the smallest number of days that DO NOT fit (25 days)
        int overflowDays = (Integer.MAX_VALUE / millisPerDay) + 1;

        // Calculate milliseconds for 25 days in int (overflow)
        int millisInInt = overflowDays * millisPerDay;

        // Calculate milliseconds for 25 days in long(accurate)
        long millisInLong = (long) overflowDays * millisPerDay;

        System.out.println("Milliseconds in 1 day: " + millisPerDay);
        System.out.println("Smallest Day that overflow: " + overflowDays);
        System.out.println("Proof in int (Overflowed): " + millisInInt);
        System.out.println("Proof in long (actual): " + millisInLong);
    }
}