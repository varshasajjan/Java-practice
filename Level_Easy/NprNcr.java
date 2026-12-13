package Level_Easy;

import java.util.Scanner;

public class NprNcr {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of items: ");
        int n = sc.nextInt();
        System.out.println("Enter the number of items to be arranged: ");
        int r = sc.nextInt();
        float npr, ncr;
        int sum_n = 1;
        int sum_r = 1;
        int sum_temp = 1;
        
        int temp = n - r;
        while(n > 0) {
            sum_n = sum_n * n;
            if(r != 0)
                sum_r = sum_r * r;
            if(temp != 0)
                sum_temp = sum_temp * temp;
            n --;
            r--;
            temp--;
        }
        npr = sum_n/sum_temp;               //nPr formula : n!/(n-r)!
        ncr = sum_n/(sum_temp * sum_r);     //nCr formula : n!/r! (n-r)!

        System.out.println("The value of nPr = " + npr);
        System.out.println("The value of nCr = " + ncr);
        sc.close();
    }
}
