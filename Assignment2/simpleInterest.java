package Assignment2;
import java.util.*;

public class simpleInterest {
    public static void main(String[] args) {
        
        int p, t; // p is for Principle, t is for Time, r is for Rate of Interest
        float r, si; //si denotes Simple Interest

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Principal amount: ");
        p = sc.nextInt();
        System.out.println("Enter the Time period: ");
        t = sc.nextInt();
        System.out.println("Enter the Rate of Interest: ");
        r = sc.nextFloat();

        si = (p*t*r)/100;
        System.out.println("The Simple Interest is: " + si);
        sc.close();
    }    
}
