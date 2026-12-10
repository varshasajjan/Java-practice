package Assignment3;
import java.util.*;

public class TriangleArea {
    public static void main(String[] args) {
        float b, h;
        float area;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Height: ");
        h = sc.nextFloat();
        System.out.println();
        System.out.print("Enter the Base length: ");
        b = sc.nextFloat();
        System.out.println();


        area = 0.5f * b * h;
        System.out.println("The area of the Triangle is: " + area + " sq.cm");

        sc.close();
    }
}
