package Simple_programs;

import java.util.Scanner;

public class AverageOfNvalues {
    public static void main(String[] args) {
        
        int count = 0;
        float sum = 0.0f;
        Scanner sc = new Scanner(System.in);
        while(true) {
                        System.out.print("Enter a value: ");
            int n = sc.nextInt();
            System.out.println();
            if(n == 0){
                System.out.println("the Average of N numbers = " + (sum/count));
                System.exit(0);
                sc.close();
            }
            else {
                sum = sum + n;
                count++;
            }
        }
    }
}
