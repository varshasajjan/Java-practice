package Assignment3;

import java.util.Scanner;

public class CirclePerimeter {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Radius of the Circle: ");
        int rad = sc.nextInt();

        float peri = 2 * 3.14f * rad;
        System.out.println("The Perimeter of this circle = " + peri);
        sc.close();
    }
}
