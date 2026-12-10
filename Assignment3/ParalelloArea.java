package Assignment3;
import java.util.*;

public class ParalelloArea {
    public static void main(String[] args) {
        
        int l, b;
        double degrees, area;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of side: ");
        l = sc.nextInt();
        System.out.println("Enter the length of base: ");
        b = sc.nextInt();
        System.out.println("Enter the Angle in degrees: ");
        degrees = sc.nextDouble();
        
        double rad = Math.toRadians(degrees);
        area = l * b * Math.sin(rad);

        System.out.println("The area of Paralellogram is " + area + "sq.m");
        sc.close();



    }    
}