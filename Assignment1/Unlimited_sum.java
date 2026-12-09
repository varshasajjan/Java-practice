package Assignment1;
import java.util.*;

public class Unlimited_sum {
    public static void main(String[] args) {
        
        int sum = 0;
        char ch = 'x';
        Scanner si = new Scanner(System.in);

        while(true) {

            System.out.println("Please enter a number: ");
            int num = si.nextInt();
            sum = sum + num;
            System.out.println("The sum is " + sum);
            if(num == ch) {
                System.exit(0);
                si.close();
            }
        }
    }
}
