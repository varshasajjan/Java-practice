package Simple_programs;

import java.util.Scanner;

public class DistanceBtwnTwoPoints {
    public static void main(String[] args) {
        
        double dist;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the co-ordinates of point A: ");
        float a1 = sc.nextFloat();
        float a2 = sc.nextFloat();
        System.out.println();
        System.out.print("Enter the co-ordinates of Point B: ");
        float b1 = sc.nextFloat();
        float b2 = sc.nextFloat();

        dist = Math.sqrt((Math.pow((a1-b1), 2.0)) + (Math.pow((a2-b2), 2.0)));
        System.out.println("The distance between points A(" + a1 + "," + a2 + ") and B(" + b1 + "," + b2 + ") = " + dist + "cm");
        sc.close();
    }
}
