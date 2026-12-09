package Assignment2;

import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int i = 2;
        int f = 0;
        System.out.print(f + " ");
        int s = 1;
        System.out.print(s + " ");

        while(i < n) {
            sum = f + s;
            f = s;
            s = sum;

            System.out.print(sum + " ");
            i++;
        }
        sc.close();
    }
}
