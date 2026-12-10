package Simple_programs;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value: ");
        int f = sc.nextInt();
        int fact = 1;

        for(int i = f; i >= 1; i--) {
            fact = fact * i;
        }
        System.out.println("The factorial of " + f + " = " + fact);
        sc.close();
    }
}
