package Assignment2;
import java.util.Scanner;
public class USD {
    public static void main(String[] args) {
        
        float dollar;
        Scanner tuff = new Scanner(System.in);
        System.out.print("Enter the amount in Rupees: ");
        float rupee = tuff.nextFloat();
        System.out.println();

        dollar = rupee/92.56f;

        System.out.println(rupee + " Rupees = $ " + dollar);
        tuff.close();
    }
}
