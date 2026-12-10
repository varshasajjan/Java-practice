package Assignment3;

import java.util.Scanner;

public class ParalelloPerimeter {
    public static void main(String[] args) {
        
        Scanner fix = new Scanner(System.in);
        System.out.print("Enter the value of length L: ");
        int l = fix.nextInt();
        System.out.println();
        System.out.print("Enter the value of breadth B: ");
        int b = fix.nextInt();
        System.out.println();

        int peri = 2 * (l + b);
        System.out.println("The Perimeter of a Paralellogram = " + peri + "m");
        fix.close();
    }
}
