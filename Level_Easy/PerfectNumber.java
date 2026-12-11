package Level_Easy;

import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        
        int s = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value: ");
        int x = sc.nextInt();
        System.out.println();

        for(int i = 1; i <= x/2; i++) {
            if(x%i == 0) {
                s = s + i;
            }
        }
        if(s == x)
            System.out.println(x + " is a perfect number");
        sc.close();
    }
}
