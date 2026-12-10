package Assignment3;

import java.util.Scanner;

public class RhombusArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of Diameter 1: ");
        int d1 = sc.nextInt();
        System.out.print("Enter the length of Diameter 2: ");
        int d2 = sc.nextInt();

        double area = d1 * d2 * (1/2.0);

        System.out.println("The area of Rhombus is: " + area + " sq.m");
        sc.close();
    }
}
