package Assignment3;
import java.util.*;
public class circleArea {
    public static void main(String[] args) {
        
        double area;
        double rad;
        System.out.println("Enter the Radius: ");
        Scanner sc = new Scanner(System.in);
        rad = sc.nextDouble();

        area = 3.14 * (Math.pow(rad, 2.0));
        System.out.println("The area of circle is " + area);

        sc.close();
    }
}