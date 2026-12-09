package Assignment2;
import java.util.*;

public class calculate {
    public static void main(String[] args) {
        
        int op;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter the operator: ");
        char ch = sc.next().trim().charAt(0);
        System.out.println("Enter a number: ");
        int num2 = sc.nextInt();

        if(ch == '+' || ch == '-' || ch == '*' || ch == '/') {

            if(ch == '+')
                op = num1 + num2;
            else if(ch == '-')
                op = num1 - num2;
            else if(ch == '*')
                op = num1 * num2;
            else
                op = num1 / num2;

            System.out.println("The total is: " + num1 + " " + ch + " " + num2 + " = " + op);
        }
        else {
            System.out.println("Invalid Operator!");
        }
            sc.close();
    }    
}
