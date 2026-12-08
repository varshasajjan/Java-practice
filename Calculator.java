import java.util.*;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ans = 0;
        while(true) {
            System.out.println("Enter the number: ");
            int a = sc.nextInt();
            System.out.println("Enter the operator: ");
            char op = sc.next().trim().charAt(0);
            System.out.println("Enter the number: ");
            int b = sc.nextInt();

            if(op == '+')
                ans = a + b;
            else if(op == '-')
                ans = a - b;
            else if(op == '*')
                ans = a * b;
            else if(op == '/') {
                if(b <= 0)
                    System.out.println("Invalid Entry!");
                else
                    ans = a / b;
            }
            else if(op == '%') {
                if(b > 0)
                    ans = a % b;
                else
                    System.out.println("Inavlid Entry!");
            }
            else if(op == 'X' || op == 'x') {
                break;
            }
            else
                System.out.println("Invalid Entry!");

            System.out.println("Ans: " + ans);
            ans = 0;
        }
        System.out.println();
        sc.close();
    }
}