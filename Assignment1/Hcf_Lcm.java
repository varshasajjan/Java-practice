package Assignment1;
import java.util.*;

public class Hcf_Lcm {
    public static void main(String[] args) {
        
        int a;
        int b;
        int c;
        int d = 1;

        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();

        c = Math.min(a,b);

        if(a > 1 && b > 1) {

            for(int i = 2; i <= c; i++) {

                if(a%i == 0 && b%i == 0) {
                    d = Math.max(d, i);
                }
            }
            System.out.println(d + " is the HCF of " + a + " and " + b + ".");

            for(int i = Math.max(a,b); i <= a*b; i++) {

                if(i%a == 0 && i%b == 0){
                    System.out.println(i + " is the LCM of " + a + " and " + b + ".");
                    break;
                }
            }
        }
        sc.close();

    }
}
