package Simple_programs;

import java.util.Scanner;

public class power {
    public static void main(String[] args) {
        
        int ans = 1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value: ");
        int x = sc.nextInt();
        System.out.println();
        System.out.print("Enter the power: ");
        int p = sc.nextInt();
        System.out.println();

        for(int i = 1; i <= p; i++) {
            ans = ans * x;
        }

        System.out.println("The exponential value of " + x +  " to the power " + p + " = " + ans);
        sc.close();
    }
}
