package Assignment2;

import java.util.Scanner;

public class amstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int m = Math.min(a, b);
        int n = Math.max(a, b);

        for (int i = m; i <= n; i++) {
            int count = 0;
            int sum = 0;
            int num = i;

            while (num > 0) {
                count++;
                num = num / 10;
            }

            num = i;
            while (num > 0) {
                int temp = num % 10;
                sum += (int) Math.pow(temp, count);
                num = num / 10;
            }

            if (i == sum) {
                System.out.println(i + " is an Armstrong number.");
            }
        }
        sc.close();
    }
}