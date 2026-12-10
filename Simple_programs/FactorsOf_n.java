package Simple_programs;

import java.util.Scanner;

public class FactorsOf_n {

    public static void main(String[] args) {
        
        Scanner fix = new Scanner(System.in);
        System.out.print("Enter the value: ");
        int n = fix.nextInt();
        System.out.println();

        if(n > 0) {
            for(int i = 1; i <= n; i++) {
                if(n % i == 0)
                    System.out.println(i + " is a factor of " + n);
            }
        }
        else
            System.out.println(n + " is not a Positive Number");
        fix.close();
    }
}
