public class ProgramSeven {
 public static void main(String[] args) {
    
    int totalMinutes = 135;

    int hours;
    int minutes;

    hours = totalMinutes / 60;
    minutes = totalMinutes % 60;

    System.out.println(totalMinutes + " minutes = " + hours + " hours " + minutes + " minutes");
 }   
}