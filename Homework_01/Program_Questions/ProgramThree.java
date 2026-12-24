public class ProgramThree {
 public static void main(String[] args) {
    
    float length = 12.5F;
    int width = 8;

    float area;
    float perimeter;

    area = (float) (length * width);
    System.out.println("Area of Rectangle: " + (area));

    perimeter = (float) (2 * (length + width));
    System.out.println("Perimeter of Rectangle: " + perimeter);
 }   
}