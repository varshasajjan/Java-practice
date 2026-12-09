package Assignment1;
import java.util.*;

public class tables {
    public static void main(String[] args) {
        
        int number;
        int mul;
        Scanner sc = new Scanner(System.in);
        number = sc.nextInt();

        for(int i = 1; i <= 10; i++) {

            mul = number*i;
            System.out.println(number + " x " + i + " = " + mul);
        }

        sc.close();
    }
}
