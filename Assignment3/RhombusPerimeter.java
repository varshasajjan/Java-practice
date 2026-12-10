package Assignment3;

import java.util.Scanner;

public class RhombusPerimeter {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of Diagonal D1: ");
        int d1 = sc.nextInt();
        System.out.println();
        System.out.print("Enter the value of Diagonal D2: ");
        int d2 = sc.nextInt();
        System.out.println();

        double peri = 2.0f * Math.sqrt((Math.pow(d1, 2)) + (Math.pow(d2, 2)));
        System.out.println("The Perimeter of Rhombus = " + peri + "m");
        sc.close();
    }
}
