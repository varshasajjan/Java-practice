package Assignment3;

import java.util.Scanner;

public class Rectanglearea {
    public static void main(String[] args) {
        
        int l, b, area;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Length in cms = ");
        l = sc.nextInt();
        System.out.println();
        System.out.print("Enter the Breadth in cms = ");
        b = sc.nextInt();
        System.out.println();

        area = l * b;
        System.out.println("The Area of this Rectangle is " + area + " sq.cm");
        sc.close();
    }
}
