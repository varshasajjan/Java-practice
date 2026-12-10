package Assignment3;

import java.util.Scanner;

public class IsoscelesTriArea {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the side in meters = ");
        float side = sc.nextFloat();
        System.out.println();

        float area = 0.5f * (float)(Math.pow(side, 2));
        System.out.println("The area of a Right Isosceles Triangle is " + area + " sq.m");
        sc.close();
    }
}
