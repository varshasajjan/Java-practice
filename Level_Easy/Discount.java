package Level_Easy;

import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the selling price: $");
        float sell = sc.nextFloat();
        System.out.println();
        System.out.print("Enter the Discount price: $");
        float dis = sc.nextFloat();
        System.out.println();
        
        if (sell > dis) {
            float discount = sell - dis;
            float per = (discount/sell) * 100.0f;

            System.out.println("The Discount on the product = " + per + " %");
            System.out.println("The Discount amount on the product is $" + discount + "/-");
        }
        else
            System.out.println("Invalid: Discount price is higher than selling price");
        sc.close();
    }
}
