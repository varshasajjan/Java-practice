//This code is written to find the value of Subtraction of sum of digits of a number from it's product.
package Simple_programs;

import java.util.Scanner;

public class Subtract_product_and_sum {
    public static void main(String[] args) {
        
        int i = 0;
        int sum = 0;
        int pro = 1;
        int d, sub;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value: ");
        int x = sc.nextInt();
        System.out.println();
        int temp = x;
        while(i < x) {
            d = x % 10;
            sum = sum + d;
            pro = pro * d;
            x = x/10;
        }

        sub = pro - sum;
        System.out.println("The Subtracted value of product and sum of digits of " + temp + " = " + sub);
        sc.close();
    }    
}
