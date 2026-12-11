package Level_Easy;

import java.util.Scanner;

public class SumOfNegAndPos {
    public static void main(String[] args) {
        
        int odd = 0, even = 0, neg = 0;
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.print("Enter a value: ");
            int x = sc.nextInt();
            System.out.println();

            if(x == 0) {
                System.out.println("The sum of all the Positive Odd Numbers = " + odd);
                System.out.println("The sum of all the Positive Even Numbers = " + even);
                System.out.println("The sum of all the Negative Numbers = " + neg);
                System.exit(0);
                sc.close();
            }
            else if(x > 0) {
                if(x%2 == 0)
                    even = even + x;
                else
                    odd = odd + x;
            }
            else
                neg = neg + x;
        }
    }
}
