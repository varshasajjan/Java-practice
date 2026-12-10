package Simple_programs;

import java.util.Scanner;

public class Infinite_max {
    public static void main(String[] args) {
        
        int m = 0;
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.print("Input a value: ");
            int x = sc.nextInt();
            if(x == 0) {
                System.out.println("The Largest value = " + m);
                System.exit(x);
                sc.close();
            }
            else {
                m = Math.max(m, x);
                x = m;
            }
        }
    }
}
