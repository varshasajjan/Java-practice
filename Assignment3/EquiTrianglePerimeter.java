package Assignment3;

import java.util.Scanner;

public class EquiTrianglePerimeter {
    public static void main(String[] args) {
        
        int side;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of side in metres: ");
        side = sc.nextInt();

        int peri = 3 * side;

        System.out.println("The Perimeter of an Equilateral Triangle = " + peri + "m");
        sc.close();
    }
}
