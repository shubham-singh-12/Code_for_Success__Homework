public class ProgramEleven {
    public static void main(String[] args) {

        byte firstSubject = 78;
        byte secondSubject = 81;
        byte thirdSubject = 85;
        byte fourthSubject = 67;
        byte fifthSubject = 89;
        
        short totalMarks;
        int average_1;
        double average_2;
        float percentage;

        totalMarks = (short) (firstSubject + secondSubject + thirdSubject + fourthSubject + fifthSubject);
        System.out.println("Total Marks: " + totalMarks);

        average_1 = totalMarks / 5;
        System.out.println("Average (using int): " + average_1);

        average_2 = (double) (totalMarks / 5);
        System.out.println("Average (using double): " + average_2);

        percentage = ((float) totalMarks / 500) * 100;
        System.out.println("Percentage: " + percentage + "%");
    }
}