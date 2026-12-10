package Assignment3;

import java.util.Scanner;

public class EquiTriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input the length of side of Equilateral Triangle in meters: ");
        int a = sc.nextInt();

        double area = (Math.pow(a, 2)) * (Math.sqrt(3)/4);
        System.out.println("The Area of Equilateral Triangle = " + area + " sq.m");
        sc.close();
    }
}
