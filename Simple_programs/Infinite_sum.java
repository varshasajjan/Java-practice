package Simple_programs;

import java.util.Scanner;

public class Infinite_sum {
    public static void main(String[] args) {
        
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.print("Enter the value: ");
            int x = sc.nextInt();
            if(x == 0){
                System.exit(0);
                sc.close();
            }
            else {
                
                sum = sum + x;
                System.out.println("The sum = " + sum);
                x = sum;
            }
        }
    }
}
