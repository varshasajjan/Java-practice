package Level_Easy;

import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        double amount;
        System.out.print("Enter the Principal Amount: ");
        float pa = sc.nextFloat();
        System.out.println();
        System.out.print("Enter the Rate of Interest (in %): ");
        int r = sc.nextInt();
        System.out.println();
        System.out.print("Enter the Time(in Years): ");
        float t = sc.nextFloat();
        System.out.println();
        System.out.println("Enter the term of years that the interest is compounded: ");
        int n = sc.nextInt();
        System.out.println();

        amount = pa * (Math.pow((1 + r/n), (n*t)));

        double ci = amount - pa;
        System.out.println("The Compound Interest for amount $" + pa + " = " + ci);
        sc.close();
    }
}
