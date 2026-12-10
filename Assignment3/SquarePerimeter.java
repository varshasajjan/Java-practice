package Assignment3;

import java.util.Scanner;

public class SquarePerimeter {
    public static void main(String[] args) {
        
        Scanner fix = new Scanner(System.in);
        System.out.print("Enter the value of side in metres: ");
        int a = fix.nextInt();
        System.out.println();

        int peri = 4 * a;
        System.out.println("The Perimeter of the Square = " + peri + "m");
        fix.close();
    }
}
